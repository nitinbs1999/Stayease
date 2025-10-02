package com.takehome.stayease.controller;

import lombok.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.takehome.stayease.dtos.BookingDTO;
import com.takehome.stayease.dtos.BookingRequest;
import com.takehome.stayease.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController
{

    private final BookingService bookingService;

    // ✅ Customer - Create booking
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/{hotelId}")
    public ResponseEntity<BookingDTO> createBooking(
            @PathVariable Long hotelId,
            @Valid @RequestBody BookingRequest request) {
            
        BookingDTO response=bookingService.createBooking(hotelId, request);
        return ResponseEntity.ok(response);
    }

    // ✅ Customer - Get booking details
    @PreAuthorize("hasAnyRole('USER','HOTEL_MANAGER','ADMIN')")
    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingDTO> getBooking(@PathVariable Long bookingId) {

        BookingDTO response=bookingService.getBookingById(bookingId);
        return ResponseEntity.ok(response);
    }

    // ✅ Manager - Cancel booking
    @PreAuthorize("hasRole('HOTEL_MANAGER')")
    @DeleteMapping("/{bookingId}")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long bookingId) {

        bookingService.cancelBooking(bookingId);
        return ResponseEntity.noContent().build();
    }
}
