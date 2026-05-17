package com.smartparking.backend.service;

import com.smartparking.backend.model.Parking;
import com.smartparking.backend.repository.ParkingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParkingService {

    private final ParkingRepository parkingRepository;

    public ParkingService(ParkingRepository parkingRepository) {
        this.parkingRepository = parkingRepository;
    }

    public List<Parking> getAllParkings() {
        return parkingRepository.findAll();
    }

    public Parking getParkingById(String id) {
        return parkingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parking introuvable"));
    }
}