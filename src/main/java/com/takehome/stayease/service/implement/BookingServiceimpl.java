package com.takehome.stayease.service.implement;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.takehome.stayease.dtos.BookingDTO;
import com.takehome.stayease.dtos.BookingRequest;
import com.takehome.stayease.entities.Booking;
import com.takehome.stayease.entities.Hotel;
import com.takehome.stayease.entities.User;
import com.takehome.stayease.exceptions.ResourceNotFoundException;
import com.takehome.stayease.repositories.BookingRepository;
import com.takehome.stayease.repositories.HotelRepository;
import com.takehome.stayease.repositories.UserRepository;
import com.takehome.stayease.service.BookingService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingServiceimpl implements BookingService
{
    private final BookingRepository bookingRepository;

    private final HotelRepository hotelRepository;

    private final UserRepository userRepository;

    @Override
    public BookingDTO getBookingById(Long bookingId) 
    {
        // TODO Auto-generated method stub
       Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        return MaptoBookingDTO(booking);      
    }

    @Override
    public BookingDTO createBooking(Long hotelId, BookingRequest request) {
        // TODO Auto-generated method stub
         //hotel exist in db
         Hotel hotel= hotelRepository.findById(hotelId).orElseThrow(()-> new ResourceNotFoundException("Hotel not found"));
         //rooms are available
         if(hotel.getAvailableRooms()<=0)
         {
            throw new ResourceNotFoundException("No rooms available for this hotel");
         }

         //validation of dates in request dto only
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate checkIn = LocalDate.parse(request.getCheckInDate(), formatter);
        LocalDate checkOut = LocalDate.parse(request.getCheckOutDate(), formatter);

        if (checkIn.isBefore(LocalDate.now())) {
            throw new RuntimeException("Check-in date must be in the future");
        }
        if (!checkOut.isAfter(checkIn)) {
            throw new RuntimeException("Check-out date must be after check-in date");
        }

         //get user from authentication detail
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();  // usually email/username
        User customer = userRepository.findByEmail(username)
            .orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));
        
        //create a booking
        Booking booking = Booking.builder()
            .customer(customer)
            .hotel(hotel)
            .checkInDate(checkIn)
            .checkOutDate(checkOut)
            .build();
         //update the no of rooms in hotel rep
         hotel.setAvailableRooms(hotel.getAvailableRooms() - 1);
         hotelRepository.save(hotel);
        
         //save the the booking in repo
         Booking savedBooking= bookingRepository.save(booking);
        return MaptoBookingDTO(savedBooking);
    }

    @Override
    public void cancelBooking(Long bookingId) 
    {
        // TODO Auto-generated method stub
        //whether booking exist 
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        
        //find hotel
        Hotel hotel = booking.getHotel();
        //update the no of rooms
        hotel.setAvailableRooms(hotel.getAvailableRooms() + 1);
        hotelRepository.save(hotel);

        bookingRepository.deleteById(bookingId);
    }
    
     private BookingDTO MaptoBookingDTO(Booking booking)
     {

        return BookingDTO.builder()
                .bookingId(booking.getId())
                .hotelId(booking.getHotel().getId())
                .checkInDate(booking.getCheckInDate().toString())
                .checkOutDate(booking.getCheckOutDate().toString())
                .build();
    }
}