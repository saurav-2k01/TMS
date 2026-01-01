package com.masti.commons.dtos;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TicketConsumptionDto {
    private Long id;
    private LocalDate date;
    private Double consumedHours;
    private TicketDto ticketDto;

    @Builder.Default
    private Boolean isActive = Boolean.TRUE;
}
