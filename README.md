# Système de Gestion de Jeux Vidéo

API REST pour gérer des jeux vidéo avec leurs avis et catégories.

## Lancement

1. Créer la base MySQL :
```sql
CREATE DATABASE videogame_db;
```

2. Modifier le mot de passe MySQL dans `application.properties` si nécessaire

3. Lancer l'application :
```bash
.\mvnw.cmd spring-boot:run
```

## Fonctionnalités

- Authentification JWT (inscription/connexion)
- CRUD complet pour les jeux, avis et catégories
- Recherche de jeux par nom ou catégorie
- Relations JPA entre entités

## API Endpoints

- `/api/auth/register` - Inscription
- `/api/auth/login` - Connexion
- `/api/videogames` - Gestion des jeux
- `/api/reviews` - Gestion des avis
- `/api/categories` - Gestion des catégories

Les routes nécessitent un token JWT (sauf register/login).

## Tests

Testé avec Postman : création d'utilisateurs, ajout de jeux/catégories/avis, recherche.


