package com.masti.commons.mappers;


import com.masti.commons.dtos.CommentDto;
import com.masti.models.CommentEntity;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class CommentMapper implements Mapper<CommentEntity, CommentDto> {
    @Resource
    private TicketMapper ticketMapper;

    @Override
    public CommentDto toDto(CommentEntity commentEntity) {
        if(Objects.isNull(commentEntity)) return null;

        return CommentDto.builder()
                .id(commentEntity.getId())
                .text(commentEntity.getText())
                .ticketDto(ticketMapper.toDto(commentEntity.getTicketEntity()))
                .isActive(commentEntity.getIsActive())
                .build();
    }

    @Override
    public CommentEntity toEntity(CommentDto commentDto) {
        if(Objects.isNull(commentDto)) return null;

        return CommentEntity.builder()
                .id(commentDto.getId())
                .text(commentDto.getText())
                .ticketEntity(ticketMapper.toEntity(commentDto.getTicketDto()))
                .isActive(commentDto.getIsActive())
                .build();
    }
}
