package com.dansmultipro.TMS.service.impl;


import com.dansmultipro.TMS.dto.ticketstatus.TicketStatusResponseDto;
import com.dansmultipro.TMS.exception.NotFoundException;
import com.dansmultipro.TMS.model.TicketStatus;
import com.dansmultipro.TMS.repository.TicketStatusRepository;
import com.dansmultipro.TMS.service.TicketStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TicketStatusServiceImpl implements TicketStatusService {

    private final TicketStatusRepository ticketStatusRepository;

    @Autowired
    public TicketStatusServiceImpl(TicketStatusRepository ticketStatusRepository) {
        this.ticketStatusRepository = ticketStatusRepository;
    }

    @Override
    public List<TicketStatusResponseDto> getAll() {
        return ticketStatusRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TicketStatusResponseDto getById(UUID id) {
        TicketStatus status = ticketStatusRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ticket status not found"));

        return toResponse(status);
    }

    private TicketStatusResponseDto toResponse(TicketStatus status) {
        TicketStatusResponseDto dto = new TicketStatusResponseDto();
        dto.setId(status.getId());
        dto.setCode(status.getCode());
        dto.setName(status.getName());
        return dto;
    }
}

