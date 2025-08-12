package edu.online.messenger.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "auth-service", url = "${feign.auth-service.url}")
public interface AuthClient {

    @PostMapping("/api/auth/check")
    boolean check(@RequestHeader("Authorization") String token);
}