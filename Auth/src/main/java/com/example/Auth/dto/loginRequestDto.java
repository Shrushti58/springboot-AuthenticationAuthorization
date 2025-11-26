package com.example.Auth.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class loginRequestDto {
    private String email;
    private String password;
}
