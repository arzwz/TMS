package com.dansmultipro.TMS.controller;

import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.ticket.CreateTicketRequestDto;
import com.dansmultipro.TMS.dto.ticket.TicketResponseDto;
import com.dansmultipro.TMS.dto.ticketmessage.CreateTicketMessageRequestDto;
import com.dansmultipro.TMS.dto.ticketmessage.TicketMessageResponseDto;
import com.dansmultipro.TMS.dto.ticketmessage.UpdateTicketMessageRequestDto;
import com.dansmultipro.TMS.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public ResponseEntity<List<TicketResponseDto>> getAll() {
        List<TicketResponseDto> responseDtos = ticketService.getAll();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketResponseDto> getById(@PathVariable UUID id) {
        TicketResponseDto responseDto = ticketService.getById(id);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CreateResponseDto> create(@Valid @RequestBody CreateTicketRequestDto request) {
        CreateResponseDto response = ticketService.createTicket(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PatchMapping("/{id}/{code_status}")
    public ResponseEntity<UpdateResponseDto> updateStatus(
            @PathVariable UUID id,
            @PathVariable("code_status") String codeStatus) {
        UpdateResponseDto responseDto = ticketService.updateStatus(id, codeStatus);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @GetMapping("/{ticketId}/messages")
    public ResponseEntity<List<TicketMessageResponseDto>> getAllMessages(@PathVariable UUID ticketId) {
        return ResponseEntity.ok(ticketService.getAllByTicketId(ticketId));
    }

    @PostMapping("/{ticketId}/messages")
    public ResponseEntity<CreateResponseDto> createMessage(@PathVariable UUID ticketId, @Valid @RequestBody CreateTicketMessageRequestDto request) {

        return ResponseEntity.status(HttpStatus.CREATED).body(ticketService.createMessage(ticketId, request));
    }

    @PatchMapping("/{ticketId}/messages/{messageId}")
    public ResponseEntity<UpdateResponseDto> updateMessage(
            @PathVariable UUID ticketId,
            @PathVariable UUID messageId,
            @Valid @RequestBody UpdateTicketMessageRequestDto request) {

        return ResponseEntity.ok(ticketService.updateMessage(ticketId, messageId, request)
        );
    }

}

