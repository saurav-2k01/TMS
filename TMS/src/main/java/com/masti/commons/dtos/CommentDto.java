package com.masti.commons.dtos;


import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CommentDto {
    private Long id;
    private String text;
    private TicketDto ticketDto;

    @Builder.Default
    private Boolean isActive = Boolean.TRUE;
}
