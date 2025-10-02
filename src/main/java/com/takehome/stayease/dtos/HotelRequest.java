package com.takehome.stayease.dtos;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HotelRequest {
    
    private String name;

    private String location;
    
    private String description;

    private Integer totalRooms;

    private Integer availableRooms;
}
