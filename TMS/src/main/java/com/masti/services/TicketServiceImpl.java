package com.masti.services;

import com.masti.commons.dtos.TicketDto;
import com.masti.commons.mappers.TicketMapper;
import com.masti.models.TicketEntity;
import com.masti.repositories.TicketRepository;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class TicketServiceImpl implements TicketService {
    @Resource
    private TicketRepository ticketRepository;
    @Resource
    private TicketMapper ticketMapper;

    @Override
    public TicketDto saveTicket(TicketDto ticketDto){
        return ticketMapper.toDto(ticketRepository.save(ticketMapper.toEntity(ticketDto)));
    }

    @Override
    public void markAsDeactive(TicketDto ticketDto){
        ticketDto.setIsActive(Boolean.FALSE);
        saveTicket(ticketDto);
    }

    @Override
    public TicketDto findById(Long id){
        return ticketMapper.toDto(ticketRepository.findById(id).orElse(null));
    }

    @Override
    public List<TicketDto> findAllTickets(){
        return ticketRepository.findAll().stream().map(ticketMapper::toDto).toList();
    }

    public Double findTotalHours(){
        return ticketRepository.findAll().stream().filter(Objects::nonNull).mapToDouble(TicketEntity::getAssignedHours).sum();
    }

    public Double findTotalConsumedHours(){
        return ticketRepository.findAll().stream().filter(Objects::nonNull).mapToDouble(TicketEntity::getConsumedHours).sum();
    }
}
