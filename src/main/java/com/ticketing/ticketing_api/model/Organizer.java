package com.ticketing.ticketing_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "organizers")
@Data
public class Organizer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long organizer_id;
}