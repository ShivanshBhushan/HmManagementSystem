package com.example.sb.airbnbapp.clone.repositories;

import com.example.sb.airbnbapp.clone.entities.Inventory;
import com.example.sb.airbnbapp.clone.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    void deleteByDateAfterAndRoom(LocalDate date, Room room);
}
