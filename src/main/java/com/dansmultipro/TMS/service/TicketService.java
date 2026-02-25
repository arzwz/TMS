package com.dansmultipro.TMS.service;

import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.ticket.CreateTicketRequestDto;
import com.dansmultipro.TMS.dto.ticket.TicketResponseDto;
import com.dansmultipro.TMS.dto.ticketmessage.CreateTicketMessageRequestDto;
import com.dansmultipro.TMS.dto.ticketmessage.TicketMessageResponseDto;
import com.dansmultipro.TMS.dto.ticketmessage.UpdateTicketMessageRequestDto;

import java.util.List;
import java.util.UUID;

public interface TicketService {

    List<TicketResponseDto> getAll();

    TicketResponseDto getById(UUID id);

    CreateResponseDto createTicket(CreateTicketRequestDto request);

    UpdateResponseDto updateStatus(UUID ticketId, String statusCode);

    List<TicketMessageResponseDto> getAllByTicketId(UUID ticketId);

    CreateResponseDto createMessage(UUID ticketId, CreateTicketMessageRequestDto request);

    UpdateResponseDto updateMessage(UUID ticketId, UUID messageId, UpdateTicketMessageRequestDto request);
}

