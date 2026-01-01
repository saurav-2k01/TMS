package com.masti.services;

import com.masti.commons.dtos.TicketConsumptionDto;
import com.masti.commons.mappers.TicketConsumptionMapper;
import com.masti.repositories.TicketConsumptionRepository;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketConsumptionServiceImpl implements TicketConsumptionService {
    @Resource
    private TicketConsumptionRepository TicketConsumptionRepository;
    @Resource
    private TicketConsumptionMapper TicketConsumptionMapper;

    @Override
    public TicketConsumptionDto saveTicketConsumption(TicketConsumptionDto TicketConsumptionDto){
        return TicketConsumptionMapper.toDto(TicketConsumptionRepository.save(TicketConsumptionMapper.toEntity(TicketConsumptionDto)));
    }

    @Override
    public void markAsDeactive(TicketConsumptionDto TicketConsumptionDto){
        TicketConsumptionDto.setIsActive(Boolean.FALSE);
        saveTicketConsumption(TicketConsumptionDto);
    }

    @Override
    public TicketConsumptionDto findById(Long id){
        return TicketConsumptionMapper.toDto(TicketConsumptionRepository.findById(id).orElse(null));
    }

    @Override
    public List<TicketConsumptionDto> findAllTicketConsumption(){
        return TicketConsumptionRepository.findAll().stream().map(TicketConsumptionMapper::toDto).toList();
    }
}
