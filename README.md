## Pixora

Pixora est une plateforme de gestion et stockage de photos conçue en architecture **microservices**.
Elle permet de gérer des albums/photos (upload), tags, favoris et partage, avec une communication asynchrone via **Kafka**
et un déploiement reproductible via **Docker**.

### Fonctionnalités (à adapter)
- Gestion utilisateurs
- Albums / photos : création, upload, suppression
- Tags + recherche
- Favoris
- Partage / permissions

### Architecture & stack
- Backend : Spring Boot (REST)
- Messaging : Kafka (events)
- Data : PostgreSQL / Supabase
- Déploiement : Docker / Docker Compose

