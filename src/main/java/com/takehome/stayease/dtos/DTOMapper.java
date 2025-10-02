package com.takehome.stayease.dtos;

import com.takehome.stayease.entities.Booking;
import com.takehome.stayease.entities.Hotel;
import com.takehome.stayease.entities.User;

public class DTOMapper {

    public static UserDTO toUserDTO(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .role(user.getRole().name())
                .build();
    }

    public static HotelDTO toHotelDTO(Hotel hotel) {
        return HotelDTO.builder()
                .id(hotel.getId())
                .name(hotel.getName())
                .location(hotel.getLocation())
                .description(hotel.getDescription())
                .totalRooms(hotel.getTotalRooms())
                .availableRooms(hotel.getAvailableRooms())
                .build();
    }

    public static BookingDTO toBookingDTO(Booking booking) {
        return BookingDTO.builder()
                .bookingId(booking.getId())
                .hotelId(booking.getHotel().getId())
                .checkInDate(booking.getCheckInDate().toString())
                .checkOutDate(booking.getCheckOutDate().toString())
                .build();
    }
}

