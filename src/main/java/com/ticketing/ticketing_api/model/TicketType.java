package com.ticketing.ticketing_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "ticket_types")
@Data
public class TicketType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticket_type_id;
}