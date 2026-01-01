package com.masti.services;

import com.masti.commons.dtos.CommentDto;

import java.util.List;

public interface CommentService {
    CommentDto saveTicket(CommentDto CommentDto);

    void markAsDeactive(CommentDto CommentDto);

    CommentDto findById(Long id);

    List<CommentDto> findAllTickets();
}
