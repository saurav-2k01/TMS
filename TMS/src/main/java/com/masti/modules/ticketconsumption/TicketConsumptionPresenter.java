package com.masti.modules.ticketconsumption;

import com.masti.commons.dtos.TicketConsumptionDto;
import com.masti.commons.dtos.TicketDto;
import com.masti.commons.events.EventBus;
import com.masti.models.TicketConsumptionEntity;
import com.masti.services.TicketConsumptionService;
import com.masti.services.TicketService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;

@Component
public class TicketConsumptionPresenter {
    public interface View{

        void init();

    }
    @Setter
    private View view;
    @Resource
    private TicketConsumptionService ticketConsumptionService;
    @Resource
    private TicketService ticketService;
    @Resource
    private EventBus eventBus;

    @PostConstruct
    private void init(){
        eventBus.register(TicketDto.class, this::update);
    }

    private TicketDto update(TicketDto ticketDto){
        return ticketService.saveTicket(ticketDto);
    }

    public List<TicketConsumptionDto> getAllTicketConsumptionDtos() {
        return ticketConsumptionService.findAllTicketConsumption();
    }

    public List<TicketDto> getAllTickets(){
        return ticketService.findAllTickets();
    }

    public void saveTicketConsumption(TicketConsumptionDto ticketConsumptionDto) {
        ticketConsumptionService.saveTicketConsumption(ticketConsumptionDto);
    }
}
