package com.dansmultipro.TMS.repository;

import com.dansmultipro.TMS.model.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TicketStatusRepository extends JpaRepository<TicketStatus, UUID> {
    Optional<TicketStatus> findByCode(String code);
}

