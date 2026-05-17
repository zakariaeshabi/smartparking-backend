package com.smartparking.backend.config;

import com.smartparking.backend.model.Parking;
import com.smartparking.backend.repository.ParkingRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ParkingRepository parkingRepository;

    public DataInitializer(ParkingRepository parkingRepository) {
        this.parkingRepository = parkingRepository;
    }

    @Override
    public void run(String... args) {

        if (parkingRepository.count() > 0) {
            return;
        }

        parkingRepository.save(new Parking(
                "morocco_mall",
                "Parking Morocco Mall",
                33.5759,
                -7.7067,
                22,
                80,
                8.0,
                "SMARTPARKING:morocco_mall",
                "ouvert"
        ));

        parkingRepository.save(new Parking(
                "anfa_place",
                "Parking Anfa Place",
                33.5991,
                -7.6636,
                18,
                60,
                7.0,
                "SMARTPARKING:anfa_place",
                "ouvert"
        ));

        parkingRepository.save(new Parking(
                "maarif",
                "Parking Maarif",
                33.5862,
                -7.6326,
                14,
                45,
                6.0,
                "SMARTPARKING:maarif",
                "ouvert"
        ));

        parkingRepository.save(new Parking(
                "twin_center",
                "Parking Twin Center",
                33.5869,
                -7.6320,
                10,
                50,
                7.5,
                "SMARTPARKING:twin_center",
                "ouvert"
        ));

        parkingRepository.save(new Parking(
                "casa_voyageurs",
                "Parking Casa Voyageurs",
                33.5899,
                -7.5907,
                25,
                100,
                5.0,
                "SMARTPARKING:casa_voyageurs",
                "ouvert"
        ));

        parkingRepository.save(new Parking(
                "hassan_ii",
                "Parking Hassan II",
                33.6084,
                -7.6325,
                16,
                70,
                6.5,
                "SMARTPARKING:hassan_ii",
                "ouvert"
        ));
    }
}