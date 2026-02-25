package com.dansmultipro.TMS.service;

import com.dansmultipro.TMS.dto.role.RoleResponseDto;

import java.util.List;
import java.util.UUID;

public interface RoleService {

    List<RoleResponseDto> getAll();

    RoleResponseDto getById(UUID id);
}

