package com.example.Auth.service;

import com.example.Auth.dto.loginRequestDto;
import com.example.Auth.dto.loginResponseDto;
import com.example.Auth.dto.signupRequestDto;
import com.example.Auth.dto.signupResponseDto;
import com.example.Auth.entity.userEntity;
import com.example.Auth.respository.userRepository;
import com.example.Auth.security.JwtUtil;
import lombok.Setter;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class userService {
    @Autowired
    private userRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;
    public signupResponseDto signup(signupRequestDto signupRequestDto) {
        userEntity user=userRepository.findByEmail(signupRequestDto.getEmail()).orElse(null);
        if(user!=null){
            throw new IllegalArgumentException("User Already Exits");
        }

        String hashedPassword=passwordEncoder.encode(signupRequestDto.getPassword());
        user=userRepository.save(userEntity.builder()
                .email(signupRequestDto.getEmail())
                .password(hashedPassword)
                .build()
        );

        return new signupResponseDto(user.getId(),user.getEmail());

    }

    public loginResponseDto login(loginRequestDto loginRequestDto) {

        userEntity user=userRepository.findByEmail(loginRequestDto.getEmail()).orElse(null);
        if(user==null){
            throw new IllegalArgumentException("User not Found");
        }
        if(!passwordEncoder.matches(loginRequestDto.getPassword(),user.getPassword())){
            throw new IllegalArgumentException("Invalid email or Password");
        }

        String token= jwtUtil.genrateToken(user.getId(),user.getEmail());

        return new loginResponseDto(token,user.getId());
    }
}
