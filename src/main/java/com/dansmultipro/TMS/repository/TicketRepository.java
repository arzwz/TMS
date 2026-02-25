package com.dansmultipro.TMS.repository;

import com.dansmultipro.TMS.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TicketRepository extends JpaRepository<Ticket, UUID> {

}

