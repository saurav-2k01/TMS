package com.masti.services;

import com.masti.commons.dtos.TicketDto;

import java.util.List;

public interface TicketService {
    TicketDto saveTicket(TicketDto ticketDto);

    void markAsDeactive(TicketDto ticketDto);

    TicketDto findById(Long id);

    List<TicketDto> findAllTickets();

    Double findTotalHours();

    Double findTotalConsumedHours();
}
