# Student Ranking App – Android & Backend API

**Student Ranking App** est une application Android permettant aux étudiants de :
- Se connecter via un système d’authentification sécurisé.
- Consulter leur **classement académique** dans la classe.

L’application communique avec un **backend PHP sécurisé** connecté à une base de données **MySQL** à travers des **API REST**.  
Un utilisateur administrateur peut gérer et mettre à jour les classements des étudiants.

Ce projet a pour objectif principal la **mise en pratique de la communication Android ↔ Backend** en respectant l’architecture **MVVM** et les bonnes pratiques Android.

---

## Objectifs du TP

- Appeler des **API REST** depuis une application Android.
- Utiliser **Retrofit** pour les requêtes HTTP.
- Implémenter le modèle **MVVM (Model – View – ViewModel)**.
- Gérer l’authentification et les rôles utilisateurs.
- Manipuler des données JSON via **Gson**.
- Gérer les appels réseau de manière **asynchrone**.
- Optimiser les performances et la réactivité de l’UI.

---

## Fonctionnalités principales

### Authentification
- Connexion par **email** et **mot de passe**.
- Validation des identifiants via le backend.
- Gestion des rôles (`student`, `admin`).

### Classement des étudiants
- Récupération du classement depuis l’API.
- Affichage dynamique dans une interface dédiée.
- Transmission sécurisée de l’identifiant utilisateur.

### Sécurité
- Authentification côté backend.
- Validation des données côté client et serveur.
- Séparation des rôles (étudiant / administrateur).

---

## Architecture de l’application (MVVM)

L’application suit strictement le modèle **MVVM** :

### 1. View (UI)
- `MainActivity` / `LoginActivity`
- `RankingActivity`
- Fichiers XML (`activity_login.xml`, `activity_ranking.xml`)

Responsabilités :
- Affichage des données
- Gestion des interactions utilisateur
- Observation des `LiveData`

---

### 2. ViewModel
- `AuthViewModel`
- `RankingViewModel`

Responsabilités :
- Contient la logique métier
- Exécute les appels réseau
- Expose les résultats via `LiveData`
- Survit aux changements de configuration

---

### 3. Model
- `LoginRequest`
- `LoginResponse`
- `Ranking`

Responsabilités :
- Représentation des données
- Mapping JSON ↔ objets Kotlin via **Gson**

---

## Communication avec le Backend (Retrofit)

### Retrofit
Retrofit est utilisé pour :
- Envoyer des requêtes HTTP (`POST`, `GET`)
- Sérialiser / désérialiser automatiquement les objets JSON

### Fichiers clés
- `ApiService.kt` : définition des endpoints
- `RetrofitClient.kt` : configuration Retrofit + Gson
- `AuthViewModel.kt` : appels API pour l’authentification
- `RankingViewModel.kt` : récupération des classements

### Avantages
- Code clair et maintenable
- Séparation logique UI / réseau
- Gestion efficace des erreurs réseau

---

## Gestion asynchrone et performances

- Les appels réseau sont effectués **en arrière-plan**.
- L’UI reste fluide et réactive.
- Aucun blocage du **Main Thread**.
- Respect des bonnes pratiques Android.

---
---

## Authors
CHAOUI RAYEN DJILLALI.

BRAHIM KHALIL.