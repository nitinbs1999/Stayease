package com.takehome.stayease.dtos;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingRequest {

    @NotNull(message = "Check-in date is required")
    private String checkInDate;   

    @NotNull(message = "Check-out date is required")
    private String checkOutDate;
}