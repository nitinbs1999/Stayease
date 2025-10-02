package com.takehome.stayease.dtos;


import lombok.*;
import com.fasterxml.jackson.annotation.JsonInclude;


@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class HotelUpdateRequest {

    private String name;
    private String location;
    private String description;
    private Integer totalRooms;
    private Integer availableRooms;
}
