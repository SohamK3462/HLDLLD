package com.user.management.service;

import com.user.management.dto.UserRegisterRequestDto;
import com.user.management.dto.UserRegisterResponseDto;

public interface UserService {

    UserRegisterResponseDto registerUser(UserRegisterRequestDto requestDto);
}
