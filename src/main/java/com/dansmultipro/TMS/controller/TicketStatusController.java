package com.dansmultipro.TMS.controller;

import com.dansmultipro.TMS.dto.ticketstatus.TicketStatusResponseDto;
import com.dansmultipro.TMS.service.TicketStatusService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("ticket-status")
public class TicketStatusController {

    private final TicketStatusService ticketStatusService;

    public TicketStatusController(TicketStatusService ticketStatusService) {
        this.ticketStatusService = ticketStatusService;
    }

    @GetMapping
    public ResponseEntity<List<TicketStatusResponseDto>> getAll() {
        List<TicketStatusResponseDto> responseDtos = ticketStatusService.getAll();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketStatusResponseDto> getById(@PathVariable UUID id) {
        TicketStatusResponseDto responseDto = ticketStatusService.getById(id);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }
}

