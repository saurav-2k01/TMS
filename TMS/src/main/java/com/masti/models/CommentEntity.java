package com.masti.models;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class CommentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String text;
    @Builder.Default
    private Boolean isActive = Boolean.TRUE;

    @ManyToOne
    private TicketEntity ticketEntity;
}
