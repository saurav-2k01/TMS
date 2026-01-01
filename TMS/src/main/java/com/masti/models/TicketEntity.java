package com.masti.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class TicketEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String ticketNo;
    private LocalDate dueDate;
    private String description;
    @Builder.Default
    private Double assignedHours = 0.0;
    @Builder.Default
    private Double consumedHours = 0.0;
    @Builder.Default
    private Double remainingHours = 0.0;
    @Builder.Default
    private Boolean isActive = Boolean.TRUE;

    @CreationTimestamp
    private LocalDateTime creationDateTime;
    @UpdateTimestamp
    private LocalDateTime updateDateTime;
    @ManyToOne
    private ProjectEntity projectEntity;
}
