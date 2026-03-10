package com.ticketing.ticketing_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "attendees")
@Data
public class Attendee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attendee_id;
}