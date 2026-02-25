package com.dansmultipro.TMS.service;

import com.dansmultipro.TMS.dto.ticketstatus.TicketStatusResponseDto;

import java.util.List;
import java.util.UUID;

public interface TicketStatusService {

    List<TicketStatusResponseDto> getAll();

    TicketStatusResponseDto getById(UUID id);
}

