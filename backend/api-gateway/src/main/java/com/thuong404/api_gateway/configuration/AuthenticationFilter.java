package com.thuong404.api_gateway.configuration;

import com.thuong404.api_gateway.dto.response.ApiResponse;
import com.thuong404.api_gateway.service.IdentityService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import tools.jackson.databind.ObjectMapper;

import java.util.Arrays;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationFilter implements GlobalFilter, Ordered {

    IdentityService identityService;
    ObjectMapper objectMapper;

    @NonFinal
    private String[] publicEndpoint = {
            "/identity/user/registration", "/identity/auth/.*"
    };

    @Value("${app.api-prefix}")
    @NonFinal
    String apiprefix;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        log.info("AuthenticationFilter...");
        if (isByPassToken(exchange.getRequest())) {
            return chain.filter(exchange);
        }

        List<String> authHeader = exchange.getRequest().getHeaders().get(HttpHeaders.AUTHORIZATION);
        if (CollectionUtils.isEmpty(authHeader)) {
            return unauthenticated(exchange.getResponse());
        }

        String token = authHeader.getFirst().replace("Bearer ", "").trim();
        log.info("Token is : {}", token);

        return identityService.introspect(token)
                .flatMap(introspectResponseApiResponse -> {
                    if (introspectResponseApiResponse.getResult() != null
                            && introspectResponseApiResponse.getResult().isValid()) {
                        log.info("Token is valid");
                        return chain.filter(exchange);
                    }
                    log.info("Token is invalid");
                    return unauthenticated(exchange.getResponse());
                })
                .onErrorResume(throwable -> {
                    log.error("Token introspection failed", throwable);
                    return unauthenticated(exchange.getResponse());
                });
    }

    private boolean isByPassToken(ServerHttpRequest request) {
        return Arrays.stream(publicEndpoint)
                .anyMatch(endpoint -> request.getURI().getPath().matches(apiprefix + endpoint));
    }

    private Mono<Void> unauthenticated(ServerHttpResponse response) {
        ApiResponse<?> apiResponse = ApiResponse.builder()
                .code(917)
                .message("Unauthenticated")
                .build();

        String jsonReponse = null;
        try {
            jsonReponse = objectMapper.writeValueAsString(apiResponse);
        } catch (Exception e) {
            throw new RuntimeException("Error serializing Apireponse", e);
        }

        response.setStatusCode(HttpStatus.UNAUTHORIZED);
        response.getHeaders().add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
        return response.writeWith(Mono.just(response.bufferFactory().wrap(jsonReponse.getBytes())));
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
