package com.takehome.stayease.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.takehome.stayease.dtos.HotelDTO;
import com.takehome.stayease.dtos.HotelRequest;
import com.takehome.stayease.dtos.HotelUpdateRequest;
import com.takehome.stayease.service.HotelService;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
@RequiredArgsConstructor
public class HotelController 
{

    private final HotelService hotelService;

    // ✅ Public - Get all hotels
    @GetMapping
    public ResponseEntity<List<HotelDTO>> getAllHotels() {

        List<HotelDTO> responses=hotelService.getAllHotels();
        return ResponseEntity.ok(responses);
    }

    // ✅ Admin - Create hotel
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<HotelDTO> createHotel(@Valid @RequestBody HotelRequest request) 
    {
        HotelDTO response= hotelService.createHotel(request);
        return ResponseEntity.ok(response);
    }

    // ✅ Manager - Update hotel
    @PreAuthorize("hasRole('HOTEL_MANAGER')")
    @PutMapping("/{hotelId}")
    public ResponseEntity<HotelDTO> updateHotel(
            @PathVariable Long hotelId,
            @Valid @RequestBody HotelUpdateRequest request) {
        
        HotelDTO response= hotelService.updateHotel(hotelId, request);
        return ResponseEntity.ok(response);
    }

    // ✅ Admin - Delete hotel
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{hotelId}")
    public ResponseEntity<Void> deleteHotel(@PathVariable Long hotelId) 
    {
        hotelService.deleteHotel(hotelId);
        return ResponseEntity.noContent().build();
    }
}
