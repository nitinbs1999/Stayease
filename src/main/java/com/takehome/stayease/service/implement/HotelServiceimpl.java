package com.takehome.stayease.service.implement;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.takehome.stayease.dtos.HotelDTO;
import com.takehome.stayease.dtos.HotelRequest;
import com.takehome.stayease.dtos.HotelUpdateRequest;
import com.takehome.stayease.entities.Hotel;
import com.takehome.stayease.exceptions.ResourceNotFoundException;
import com.takehome.stayease.repositories.HotelRepository;
import com.takehome.stayease.service.HotelService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HotelServiceimpl implements HotelService{

    private final HotelRepository hotelRepository;

    @Override
    public List<HotelDTO> getAllHotels()
     {
        // TODO Auto-generated method stub

        return hotelRepository.findAll().stream() 
                                        .map(this::mapToPublicHotelDTO)
                                        .collect(Collectors.toList());

    }

    @Override
    public HotelDTO createHotel(HotelRequest request)
     {
        // TODO Auto-generated method stub

        Integer totalRooms = request.getTotalRooms();
        Integer availableRooms = request.getAvailableRooms();

        // Default availableRooms = totalRooms if not provided
        if (totalRooms == null && availableRooms == null) {
            totalRooms = 1;       // default at least 1 room
            availableRooms = 1;
        } else if (totalRooms == null) {
            totalRooms = availableRooms;
        } else if (availableRooms == null) {
            availableRooms = totalRooms;
        }
                
        Hotel hotel =Hotel.builder()
                           .name(request.getName())
                           .description(request.getDescription())
                           .availableRooms(availableRooms)
                           .totalRooms(totalRooms)
                           .location(request.getLocation())
                           .build();
        //save
          Hotel savedHotel=hotelRepository.save(hotel);

        return mapToFullHotelDTO(savedHotel);
    }

    @Override
    public HotelDTO updateHotel(Long hotelId, HotelUpdateRequest request) 
    {
        // TODO Auto-generated method stub

        Hotel hotel= hotelRepository.findById(hotelId).orElseThrow(()-> new ResourceNotFoundException("Hotel not found"));

        if (request.getName() != null) hotel.setName(request.getName());
        if (request.getLocation() != null) hotel.setLocation(request.getLocation());
        if (request.getDescription() != null) hotel.setDescription(request.getDescription());
        if (request.getTotalRooms() != null) hotel.setTotalRooms(request.getTotalRooms());
        if (request.getAvailableRooms() != null) hotel.setAvailableRooms(request.getAvailableRooms());


        //save
       Hotel saveHotel=hotelRepository.save(hotel);

       //return the dto
       return mapToUpdateHotelDTO(saveHotel);

    }

    @Override
    public void deleteHotel(Long hotelId) {
        // TODO Auto-generated method stub
         if (!hotelRepository.existsById(hotelId)) {
            throw new ResourceNotFoundException("Hotel not found");
        }
        hotelRepository.deleteById(hotelId);
    }

   
    // ========== Mapper methods ==========

    // Public endpoint: list hotels
    private HotelDTO mapToPublicHotelDTO(Hotel hotel) {
        return HotelDTO.builder()
                .id(hotel.getId())
                .name(hotel.getName())
                .location(hotel.getLocation())
                .description(hotel.getDescription())
                .availableRooms(hotel.getAvailableRooms())
                .build();
    }

    // Full DTO (create, admin endpoints)
    private HotelDTO mapToFullHotelDTO(Hotel hotel) {

        return HotelDTO.builder()
                .id(hotel.getId())
                .name(hotel.getName())
                .location(hotel.getLocation())
                .description(hotel.getDescription())
                .totalRooms(hotel.getTotalRooms())
                .availableRooms(hotel.getAvailableRooms())
                .build();
    }

    // For update response (only a few fields)
    private HotelDTO mapToUpdateHotelDTO(Hotel hotel)
    {
        return HotelDTO.builder()
                .id(hotel.getId())
                .name(hotel.getName())
                .availableRooms(hotel.getAvailableRooms())
                .build();
    }
    
}
