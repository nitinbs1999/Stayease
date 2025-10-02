package com.takehome.stayease.entities;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "hotels")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String location;

    private String description;

    @Column(nullable = false)
    private Integer totalRooms=0;

    @Column(nullable = false)
    private Integer availableRooms=0;
}
