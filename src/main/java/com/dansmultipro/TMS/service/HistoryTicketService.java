package com.dansmultipro.TMS.service;


import com.dansmultipro.TMS.dto.historyticket.HistoryTicketResponseDto;

import java.util.List;

public interface HistoryTicketService {

    List<HistoryTicketResponseDto> getAll();

}

