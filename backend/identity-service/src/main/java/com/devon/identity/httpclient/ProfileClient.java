package com.devon.identity.httpclient;

import com.devon.identity.dto.request.ProfileCreateRequest;
import com.devon.identity.dto.response.UserProfileReponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "profile-service", url = "http://localhost:8081/profile")
public interface ProfileClient {
    @PostMapping(value = "/internal/users", produces = MediaType.APPLICATION_JSON_VALUE)
    UserProfileReponse createProfile(@RequestBody ProfileCreateRequest profileCreateRequest);

    @DeleteMapping(value = "/internal/users/{userId}")
    void deleteProfile(@PathVariable("userId") String userId);
}
