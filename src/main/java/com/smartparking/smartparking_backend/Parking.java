package com.smartparking.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Parking {

    @Id
    private String id;

    private String nom;
    private double latitude;
    private double longitude;
    private int placesDisponibles;
    private int placesTotales;
    private double prixParHeure;
    private String qrCode;
    private String statut;

    public Parking() {
    }

    public Parking(String id, String nom, double latitude, double longitude,
                   int placesDisponibles, int placesTotales,
                   double prixParHeure, String qrCode, String statut) {
        this.id = id;
        this.nom = nom;
        this.latitude = latitude;
        this.longitude = longitude;
        this.placesDisponibles = placesDisponibles;
        this.placesTotales = placesTotales;
        this.prixParHeure = prixParHeure;
        this.qrCode = qrCode;
        this.statut = statut;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public int getPlacesDisponibles() {
        return placesDisponibles;
    }

    public int getPlacesTotales() {
        return placesTotales;
    }

    public double getPrixParHeure() {
        return prixParHeure;
    }

    public String getQrCode() {
        return qrCode;
    }

    public String getStatut() {
        return statut;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public void setPlacesDisponibles(int placesDisponibles) {
        this.placesDisponibles = placesDisponibles;
    }

    public void setPlacesTotales(int placesTotales) {
        this.placesTotales = placesTotales;
    }

    public void setPrixParHeure(double prixParHeure) {
        this.prixParHeure = prixParHeure;
    }

    public void setQrCode(String qrCode) {
        this.qrCode = qrCode;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}