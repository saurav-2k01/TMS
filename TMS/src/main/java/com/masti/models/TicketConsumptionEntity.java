package com.masti.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class TicketConsumptionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    private Double consumedHours;
    @Builder.Default
    private Boolean isActive = Boolean.TRUE;

    @ManyToOne
    private TicketEntity ticketEntity;
}
