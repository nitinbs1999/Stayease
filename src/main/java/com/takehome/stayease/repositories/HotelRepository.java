package com.takehome.stayease.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.takehome.stayease.entities.Hotel;
@Repository
public interface HotelRepository extends JpaRepository <Hotel, Long>{
    
}
