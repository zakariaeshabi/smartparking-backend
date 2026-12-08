![SmartParking API](docs/assets/banner.svg)

# SmartParking API

Backend REST de l'[application Android SmartParking](https://github.com/zakariaeshabi/SmartParking-project). Il expose les parkings de démonstration et gère la réservation d'une place avec mise à jour de la disponibilité.

**Java 17 · Spring Boot 3.3.5 · Spring Data JPA · H2 · Maven**

## Fonctionnement

~~~mermaid
flowchart LR
  A[Android / Retrofit] --> C[Contrôleurs REST]
  C --> S[Services métier]
  S --> R[Repositories JPA]
  R --> D[(H2 en mémoire)]
~~~

Les parkings sont initialisés au démarrage par DataInitializer. La réservation vérifie qu'une place est disponible, décrémente le compteur et enregistre la réservation dans une transaction. Le numéro de place est une attribution simplifiée de démonstration.

## Démarrage

Prérequis : JDK 17. Le wrapper Maven est fourni.

~~~powershell
git clone https://github.com/zakariaeshabi/smartparking-backend.git
cd smartparking-backend
.mvnw.cmd spring-boot:run
~~~

Sur Linux/macOS : **./mvnw spring-boot:run**. L'API écoute sur **http://localhost:8080**.

| Ressource | Méthode et chemin |
|---|---|
| Liste des parkings | GET /api/parkings |
| Détail d'un parking | GET /api/parkings/{id} |
| Création d'une réservation | POST /api/reservations |
| Réservations d'un utilisateur | GET /api/reservations/user/{email} |

~~~json
{
  "parkingId": "identifiant-retourne-par-api",
  "emailUtilisateur": "demo@example.com"
}
~~~

Utiliser un identifiant de parking renvoyé par GET /api/parkings.

La console H2 locale est disponible sur **/h2-console**, avec l'URL JDBC **jdbc:h2:mem:smartparkingdb**. L'utilisateur local est sa, sans mot de passe dans cette configuration de démonstration. Les données H2 ne persistent pas au redémarrage.

## Structure

~~~text
src/main/java/                     Contrôleurs, services, modèles et repositories
src/main/resources/application.properties
src/test/java/                     Test de contexte Spring
pom.xml                            Dépendances et plugin Spring Boot
mvnw / mvnw.cmd                    Wrapper Maven
~~~

## Vérification

~~~powershell
.mvnw.cmd verify
~~~

Le test de contexte existant ne couvre pas tous les parcours de réservation. L'email reçu dans une requête n'est pas une preuve d'identité : cette version ne valide pas les jetons Firebase côté serveur. La protection des API, la gestion des erreurs métier et les réservations concurrentes doivent être renforcées pour un déploiement public.

## Sécurité et contribution

Consulter [SECURITY.md](SECURITY.md) pour la configuration locale et les signalements. Pour proposer une modification, ouvrir une branche avec une description du problème, les changements et les vérifications effectuées. Utiliser uniquement des données fictives dans les exemples et captures.

## Autres projets

[SmartRecruit IA](https://github.com/zakariaeshabi/SmartRecruitIA) · [SmartParking Android](https://github.com/zakariaeshabi/SmartParking-project) · [API SmartParking](https://github.com/zakariaeshabi/smartparking-backend) · [Med-RDV](https://github.com/zakariaeshabi/Med-RDV) · [EMSI Connect](https://github.com/zakariaeshabi/EMSI_Connect_Supabase) · [Prototype Flutter](https://github.com/zakariaeshabi/Trying_flutter)
