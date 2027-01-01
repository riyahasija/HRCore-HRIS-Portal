package com.workSync.workSync.dtos;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class RegisterRequestDTO {
    private String username;
    private String pass;
    private String email;
    private String phone;
    private UserRole role;
}
