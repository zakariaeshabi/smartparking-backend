package com.smartparking.backend.service;

import com.smartparking.backend.dto.ReservationRequest;
import com.smartparking.backend.model.Parking;
import com.smartparking.backend.model.Reservation;
import com.smartparking.backend.repository.ParkingRepository;
import com.smartparking.backend.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ParkingRepository parkingRepository;

    public ReservationService(ReservationRepository reservationRepository,
                              ParkingRepository parkingRepository) {
        this.reservationRepository = reservationRepository;
        this.parkingRepository = parkingRepository;
    }

    @Transactional
    public Reservation reserverPlace(ReservationRequest request) {

        Parking parking = parkingRepository.findById(request.getParkingId())
                .orElseThrow(() -> new RuntimeException("Parking introuvable"));

        if (parking.getPlacesDisponibles() <= 0) {
            throw new RuntimeException("Aucune place disponible");
        }

        int nouvelleDisponibilite = parking.getPlacesDisponibles() - 1;
        parking.setPlacesDisponibles(nouvelleDisponibilite);

        String numeroPlace = calculerPlaceProche(nouvelleDisponibilite);

        Reservation reservation = new Reservation(
                parking.getId(),
                parking.getNom(),
                request.getEmailUtilisateur(),
                numeroPlace,
                parking.getPrixParHeure(),
                "confirmée",
                LocalDateTime.now()
        );

        parkingRepository.save(parking);

        return reservationRepository.save(reservation);
    }

    public List<Reservation> getReservationsByEmail(String email) {
        return reservationRepository.findByEmailUtilisateur(email);
    }

    private String calculerPlaceProche(int placesDisponibles) {
        if (placesDisponibles >= 20) return "A-1";
        if (placesDisponibles >= 15) return "A-2";
        if (placesDisponibles >= 10) return "A-3";
        if (placesDisponibles >= 5) return "A-4";
        return "A-5";
    }
}