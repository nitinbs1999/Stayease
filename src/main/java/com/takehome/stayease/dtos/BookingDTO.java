package com.takehome.stayease.dtos;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookingDTO
{
 
    private Long bookingId;
    private Long hotelId;
    private String checkInDate;   // use String in DTO (ISO: yyyy-MM-dd)
    private String checkOutDate;
}
