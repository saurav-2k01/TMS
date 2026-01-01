package com.masti.commons.dtos;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TicketDto {
    private Long id;
    private String ticketNo;
    private String description;
    @Builder.Default
    private Double assignedHours = 0.0;
    @Builder.Default
    private Double consumedHours = 0.0;
    @Builder.Default
    private Double remainingHours = 0.0;
    private LocalDateTime creationDate;
    private LocalDateTime updateDate;
    private LocalDate dueDate;

    @Builder.Default
    private Boolean isActive = Boolean.TRUE;
    private ProjectDto projectDto;

    public Double getRemainingHours() {
        if (assignedHours == null || consumedHours == null)  return null;
        return assignedHours - consumedHours;
    }


}
