package com.masti.commons.mappers;

import com.masti.commons.dtos.TicketDto;
import com.masti.models.TicketEntity;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class TicketMapper implements Mapper<TicketEntity, TicketDto>{
    @Resource
    private ProjectMapper projectMapper;

    @Override
    public TicketDto toDto(TicketEntity ticketEntity) {
        if(Objects.isNull(ticketEntity)) return null;

        return TicketDto.builder()
                .id(ticketEntity.getId())
                .ticketNo(ticketEntity.getTicketNo())
                .description(ticketEntity.getDescription())
                .consumedHours(ticketEntity.getConsumedHours())
                .assignedHours(ticketEntity.getAssignedHours())
                .remainingHours(ticketEntity.getRemainingHours())
                .dueDate(ticketEntity.getDueDate())
                .creationDate(ticketEntity.getCreationDateTime())
                .updateDate(ticketEntity.getUpdateDateTime())
                .projectDto(projectMapper.toDto(ticketEntity.getProjectEntity()))
                .isActive(ticketEntity.getIsActive())
                .build();
    }

    @Override
    public TicketEntity toEntity(TicketDto ticketDto) {
        if(Objects.isNull(ticketDto)) return null;

        return TicketEntity.builder()
                .id(ticketDto.getId())
                .ticketNo(ticketDto.getTicketNo())
                .description(ticketDto.getDescription())
                .consumedHours(ticketDto.getConsumedHours())
                .assignedHours(ticketDto.getAssignedHours())
                .remainingHours(ticketDto.getRemainingHours())
                .dueDate(ticketDto.getDueDate())
                .creationDateTime(ticketDto.getCreationDate())
                .updateDateTime(ticketDto.getUpdateDate())
                .projectEntity(projectMapper.toEntity(ticketDto.getProjectDto()))
                .isActive(ticketDto.getIsActive())
                .build();
    }
}
