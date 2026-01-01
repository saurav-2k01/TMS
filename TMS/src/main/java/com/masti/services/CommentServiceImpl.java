package com.masti.services;

import com.masti.commons.dtos.CommentDto;
import com.masti.commons.mappers.CommentMapper;
import com.masti.repositories.CommentRepository;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {
    @Resource
    private CommentRepository CommentRepository;
    @Resource
    private CommentMapper CommentMapper;

    @Override
    public CommentDto saveTicket(CommentDto CommentDto){
        return CommentMapper.toDto(CommentRepository.save(CommentMapper.toEntity(CommentDto)));
    }

    @Override
    public void markAsDeactive(CommentDto CommentDto){
        CommentDto.setIsActive(Boolean.FALSE);
        saveTicket(CommentDto);
    }

    @Override
    public CommentDto findById(Long id){
        return CommentMapper.toDto(CommentRepository.findById(id).orElse(null));
    }

    @Override
    public List<CommentDto> findAllTickets(){
        return CommentRepository.findAll().stream().map(CommentMapper::toDto).toList();
    }
}
