package com.dansmultipro.TMS.repository;

import com.dansmultipro.TMS.model.TicketMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TicketMessageRepository extends JpaRepository<TicketMessage, UUID> {

    Optional<TicketMessage> findByTicketId(UUID id);

    Optional<TicketMessage> findByIdAndTicketId(UUID messageId, UUID ticketId);
}
