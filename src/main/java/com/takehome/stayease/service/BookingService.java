package com.takehome.stayease.service;

import com.takehome.stayease.dtos.BookingDTO;
import com.takehome.stayease.dtos.BookingRequest;
import com.takehome.stayease.entities.Booking;

import jakarta.validation.Valid;

public interface BookingService {

    BookingDTO getBookingById(Long bookingId);

    BookingDTO createBooking(Long hotelId, BookingRequest request);

    void cancelBooking(Long bookingId);
    
}
