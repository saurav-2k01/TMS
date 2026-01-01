package com.masti.commons.mappers;

import com.masti.commons.dtos.TicketConsumptionDto;
import com.masti.models.TicketConsumptionEntity;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class TicketConsumptionMapper implements Mapper<TicketConsumptionEntity, TicketConsumptionDto> {
    @Resource
    private TicketMapper ticketMapper;

    @Override
    public TicketConsumptionDto toDto(TicketConsumptionEntity ticketConsumptionEntity) {
        if(Objects.isNull(ticketConsumptionEntity)) return null;

        return TicketConsumptionDto.builder()
                .id(ticketConsumptionEntity.getId())
                .date(ticketConsumptionEntity.getDate())
                .consumedHours(ticketConsumptionEntity.getConsumedHours())
                .ticketDto(ticketMapper.toDto(ticketConsumptionEntity.getTicketEntity()))
                .isActive(ticketConsumptionEntity.getIsActive())
                .build();
    }

    @Override
    public TicketConsumptionEntity toEntity(TicketConsumptionDto ticketConsumptionDto) {
        if(Objects.isNull(ticketConsumptionDto)) return null;

        return TicketConsumptionEntity.builder()
                .id(ticketConsumptionDto.getId())
                .date(ticketConsumptionDto.getDate())
                .consumedHours(ticketConsumptionDto.getConsumedHours())
                .ticketEntity(ticketMapper.toEntity(ticketConsumptionDto.getTicketDto()))
                .isActive(ticketConsumptionDto.getIsActive())
                .build();
    }
}
