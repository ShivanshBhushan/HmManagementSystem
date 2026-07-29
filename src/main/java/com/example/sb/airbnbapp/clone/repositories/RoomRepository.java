package com.example.sb.airbnbapp.clone.repositories;

import com.example.sb.airbnbapp.clone.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
}
