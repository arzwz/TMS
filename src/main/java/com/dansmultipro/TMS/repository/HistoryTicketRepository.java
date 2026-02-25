package com.dansmultipro.TMS.repository;

import com.dansmultipro.TMS.model.HistoryTicket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface HistoryTicketRepository extends JpaRepository<HistoryTicket, UUID> {

}

