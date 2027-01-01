package com.workSync.workSync.models;

import com.workSync.workSync.dtos.UserRole;
import lombok.*;

@Getter
@AllArgsConstructor
@Setter
@NoArgsConstructor
@ToString
public class User {
    int id;
    String username;
    String pass;
    String email;
    String phone;
    String password;
    private UserRole userRole;
}
