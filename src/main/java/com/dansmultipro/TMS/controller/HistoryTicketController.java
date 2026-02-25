package com.dansmultipro.TMS.controller;

import com.dansmultipro.TMS.dto.historyticket.HistoryTicketResponseDto;
import com.dansmultipro.TMS.service.HistoryTicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("tickets-history")
public class HistoryTicketController {
    private final HistoryTicketService service;

    public HistoryTicketController(HistoryTicketService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<HistoryTicketResponseDto>> getALl() {
        List<HistoryTicketResponseDto> responseDtos = service.getAll();
        return new ResponseEntity<>(responseDtos, HttpStatus.OK);
    }
}
