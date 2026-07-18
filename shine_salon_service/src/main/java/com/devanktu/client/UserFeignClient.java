package com.devanktu.client;

import com.devanktu.payload.request.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient("SHINE-USER-SERVICE")
public interface UserFeignClient {

    @GetMapping("/api/users/{userId}")
    ResponseEntity<UserDto> getUserById(@PathVariable("userId") Long id) throws Exception;

    @GetMapping("/api/users/profile")
    ResponseEntity<UserDto> getUserProfile(@RequestHeader("Authorization") String jwt) throws Exception;

}
