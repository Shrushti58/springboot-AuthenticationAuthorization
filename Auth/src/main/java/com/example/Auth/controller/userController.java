package com.example.Auth.controller;

import com.example.Auth.dto.loginRequestDto;
import com.example.Auth.dto.loginResponseDto;
import com.example.Auth.dto.signupRequestDto;
import com.example.Auth.dto.signupResponseDto;
import com.example.Auth.service.userService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class userController {

        private final userService userService;
        @PostMapping("/signup")
        public ResponseEntity<signupResponseDto> signup(@RequestBody signupRequestDto signupRequestDto){
            return ResponseEntity.ok(userService.signup(signupRequestDto));
        }

        @PostMapping("/login")
        public ResponseEntity<loginResponseDto> login(@RequestBody loginRequestDto loginRequestDto){
            return ResponseEntity.ok(userService.login(loginRequestDto));
        }

        @GetMapping("/demo")
    public String demo(){
            return "Demo";
    }


}
