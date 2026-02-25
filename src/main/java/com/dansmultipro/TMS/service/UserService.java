package com.dansmultipro.TMS.service;

import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.DeleteResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.auth.UpdatePasswordRequestDto;
import com.dansmultipro.TMS.dto.user.CreateUserRequestDto;
import com.dansmultipro.TMS.dto.user.UpdateUserRequestDto;
import com.dansmultipro.TMS.dto.user.UserResponseDto;
import com.dansmultipro.TMS.model.User;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;
import java.util.UUID;

public interface UserService extends UserDetailsService {

    List<UserResponseDto> getAll();

    UserResponseDto getById(UUID id);

    CreateResponseDto create(CreateUserRequestDto request);

    UpdateResponseDto update(UUID id, UpdateUserRequestDto request);

    DeleteResponseDto delete(UUID id);

    UpdateResponseDto changePassword(UpdatePasswordRequestDto request);

    User findByEmail(String email);
}

