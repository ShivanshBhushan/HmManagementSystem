package com.example.sb.airbnbapp.clone.service;

import com.example.sb.airbnbapp.clone.entities.Inventory;
import com.example.sb.airbnbapp.clone.entities.Room;

public interface InventoryService {

    void setInventoryForAYear(Room room);

    void deleteFutureInventories(Room room);
}
