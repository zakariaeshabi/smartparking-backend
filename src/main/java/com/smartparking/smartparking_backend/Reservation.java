package com.smartparking.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String parkingId;
    private String nomParking;
    private String emailUtilisateur;
    private String numeroPlace;
    private double prix;
    private String statut;
    private LocalDateTime dateReservation;

    public Reservation() {
    }

    public Reservation(String parkingId, String nomParking, String emailUtilisateur,
                       String numeroPlace, double prix, String statut,
                       LocalDateTime dateReservation) {
        this.parkingId = parkingId;
        this.nomParking = nomParking;
        this.emailUtilisateur = emailUtilisateur;
        this.numeroPlace = numeroPlace;
        this.prix = prix;
        this.statut = statut;
        this.dateReservation = dateReservation;
    }

    public Long getId() {
        return id;
    }

    public String getParkingId() {
        return parkingId;
    }

    public String getNomParking() {
        return nomParking;
    }

    public String getEmailUtilisateur() {
        return emailUtilisateur;
    }

    public String getNumeroPlace() {
        return numeroPlace;
    }

    public double getPrix() {
        return prix;
    }

    public String getStatut() {
        return statut;
    }

    public LocalDateTime getDateReservation() {
        return dateReservation;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setParkingId(String parkingId) {
        this.parkingId = parkingId;
    }

    public void setNomParking(String nomParking) {
        this.nomParking = nomParking;
    }

    public void setEmailUtilisateur(String emailUtilisateur) {
        this.emailUtilisateur = emailUtilisateur;
    }

    public void setNumeroPlace(String numeroPlace) {
        this.numeroPlace = numeroPlace;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public void setDateReservation(LocalDateTime dateReservation) {
        this.dateReservation = dateReservation;
    }
}