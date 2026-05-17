package com.smartparking.backend.controller;

import com.smartparking.backend.dto.ReservationRequest;
import com.smartparking.backend.model.Reservation;
import com.smartparking.backend.service.ReservationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin("*")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping
    public Reservation reserver(@RequestBody ReservationRequest request) {
        return reservationService.reserverPlace(request);
    }

    @GetMapping("/user/{email}")
    public List<Reservation> getReservationsByEmail(@PathVariable String email) {
        return reservationService.getReservationsByEmail(email);
    }
}