package com.user.management.dto;

import com.user.management.model.Role;
import lombok.Data;

@Data
public class UserRegisterRequestDto {

    private String username;
    private String email;
    private String password;
    private String phoneNumber;
    private Role role;
}
