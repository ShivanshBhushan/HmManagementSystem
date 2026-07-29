package com.example.sb.airbnbapp.clone.repositories;

import com.example.sb.airbnbapp.clone.entities.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
}
