package com.smartparking.backend.dto;

public class ReservationRequest {

    private String parkingId;
    private String emailUtilisateur;

    public ReservationRequest() {
    }

    public ReservationRequest(String parkingId, String emailUtilisateur) {
        this.parkingId = parkingId;
        this.emailUtilisateur = emailUtilisateur;
    }

    public String getParkingId() {
        return parkingId;
    }

    public String getEmailUtilisateur() {
        return emailUtilisateur;
    }

    public void setParkingId(String parkingId) {
        this.parkingId = parkingId;
    }

    public void setEmailUtilisateur(String emailUtilisateur) {
        this.emailUtilisateur = emailUtilisateur;
    }
}