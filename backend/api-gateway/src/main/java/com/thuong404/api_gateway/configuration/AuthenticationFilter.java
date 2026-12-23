package com.thuong404.api_gateway.configuration;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationFilter implements GlobalFilter, Ordered {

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
        if(isByPassToken(exchange.getRequest())){
            return chain.filter(exchange);
        }else {
            log.info("Request is not public endpoint, token validation required");
        }
        List<String> authHeader = exchange.getRequest().getHeaders().get(HttpHeaders.AUTHORIZATION);
        if(CollectionUtils.isEmpty(authHeader)){
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
        String token = authHeader.getFirst().replace("Bearer ", " ");
        log.info("Token is :" +token);
        return chain.filter(exchange);
    }


    private boolean isByPassToken(ServerHttpRequest request) {
        return Arrays.stream(publicEndpoint).anyMatch(endpoint -> request.getURI().getPath().matches(apiprefix+ endpoint));
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
