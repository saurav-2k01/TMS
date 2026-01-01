package com.masti.modules.ticket;

import com.masti.commons.dtos.ProjectDto;
import com.masti.commons.dtos.TicketDto;
import com.masti.services.ProjectService;
import com.masti.services.TicketService;
import com.masti.services.TicketServiceImpl;
import jakarta.annotation.Resource;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TicketPresenter {
    public interface View{
        void init();
    }
    @Resource
    private TicketService ticketService;
    @Resource
    private ProjectService projectService;
    @Setter
    private View view;

    public List<TicketDto> getAllTickets(){
        return ticketService.findAllTickets();
    }

    public List<ProjectDto> getAllProjects(){
        return projectService.findAllProjects();
    }

    public void saveTicket(TicketDto ticketDto){
        ticketService.saveTicket(ticketDto);
    }

    public Double getTotalAssignedHours(){
        return ticketService.findTotalHours();
    }

    public Double getTotalConsumedHours(){
        return ticketService.findTotalConsumedHours();
    }

}
