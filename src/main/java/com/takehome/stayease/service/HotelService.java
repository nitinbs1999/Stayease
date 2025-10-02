package com.takehome.stayease.service;

import java.util.List;

import com.takehome.stayease.dtos.HotelDTO;
import com.takehome.stayease.dtos.HotelRequest;
import com.takehome.stayease.dtos.HotelUpdateRequest;
import jakarta.validation.Valid;

public interface HotelService {

    List<HotelDTO> getAllHotels();

    HotelDTO createHotel(HotelRequest request);

    HotelDTO updateHotel(Long hotelId, HotelUpdateRequest request);

    void deleteHotel(Long hotelId);
    
}
