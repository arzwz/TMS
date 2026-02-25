package com.dansmultipro.TMS.dto.historyticket;

import java.time.LocalDateTime;
import java.util.UUID;

public class HistoryTicketResponseDto {

    private UUID id;

    private UUID ticketId;
    private String ticketCode;
    private String ticketStatusName;


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getTicketId() {
        return ticketId;
    }

    public void setTicketId(UUID ticketId) {
        this.ticketId = ticketId;
    }

    public String getTicketCode() {
        return ticketCode;
    }

    public void setTicketCode(String ticketCode) {
        this.ticketCode = ticketCode;
    }

    public String getTicketStatusName() {
        return ticketStatusName;
    }

    public void setTicketStatusName(String ticketStatusName) {
        this.ticketStatusName = ticketStatusName;
    }

}

