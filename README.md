# SmartParking Backend - Spring Boot

Ce projet représente le backend personnalisé de l'application SmartParking.

## Application Android associée

Lien de l'application Android :  
[https://github.com/zakariaeshabi/SmartParking-project](https://github.com/zakariaeshabi/SmartParking-project)

## Rôle du backend

Le backend Spring Boot gère la logique métier de l'application :

- Récupération des parkings
- Consultation d'un parking précis
- Création d'une réservation
- Vérification des places disponibles
- Diminution du nombre de places après réservation

## API REST

```text
GET /api/parkings
GET /api/parkings/{id}
POST /api/reservations
GET /api/reservations/user/{email}
```
