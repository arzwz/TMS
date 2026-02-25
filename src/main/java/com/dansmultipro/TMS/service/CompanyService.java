package com.dansmultipro.TMS.service;

import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.DeleteResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.company.CompanyRequestDto;
import com.dansmultipro.TMS.dto.company.CompanyResponseDto;

import java.util.List;
import java.util.UUID;

public interface CompanyService {

    List<CompanyResponseDto> getAll();

    CompanyResponseDto getById(UUID id);

    CreateResponseDto create(CompanyRequestDto request);

    UpdateResponseDto update(UUID id, CompanyRequestDto request);

    DeleteResponseDto delete(UUID id);
}

