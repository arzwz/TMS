package com.dansmultipro.TMS.service.impl;

import com.dansmultipro.TMS.dto.historyticket.HistoryTicketResponseDto;
import com.dansmultipro.TMS.model.HistoryTicket;
import com.dansmultipro.TMS.repository.HistoryTicketRepository;
import com.dansmultipro.TMS.service.HistoryTicketService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistoryTicketServiceImpl implements HistoryTicketService {

    private final HistoryTicketRepository historyTicketRepository;

    public HistoryTicketServiceImpl(HistoryTicketRepository historyTicketRepository) {
        this.historyTicketRepository = historyTicketRepository;

    }

    @Override
    public List<HistoryTicketResponseDto> getAll() {
        return historyTicketRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private HistoryTicketResponseDto toResponse(HistoryTicket history) {

        HistoryTicketResponseDto dto = new HistoryTicketResponseDto();
        dto.setId(history.getId());
        dto.setTicketCode(history.getTicket().getCode());
        dto.setTicketStatusName(history.getTicketStatus().getName());
        return dto;
    }
}

