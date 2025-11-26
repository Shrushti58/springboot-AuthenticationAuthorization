package com.example.Auth.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class loginResponseDto {
    private String jwt;
    private Long userId;
}
