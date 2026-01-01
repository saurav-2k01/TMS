package com.masti.services;

import com.masti.commons.dtos.TicketConsumptionDto;

import java.util.List;

public interface TicketConsumptionService {
    TicketConsumptionDto saveTicketConsumption(TicketConsumptionDto TicketConsumptionDto);

    void markAsDeactive(TicketConsumptionDto TicketConsumptionDto);

    TicketConsumptionDto findById(Long id);

    List<TicketConsumptionDto> findAllTicketConsumption();
}
