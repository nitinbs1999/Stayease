package com.takehome.stayease.dtos;

import lombok.*;
import com.fasterxml.jackson.annotation.JsonInclude;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class HotelDTO {
    private Long id;
    private String name;
    private String location;
    private String description;
    private Integer totalRooms;
    private Integer availableRooms;
}

