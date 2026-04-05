# 🧪 Guide de Test Postman - API Foyer

## Base URL: `http://localhost:8081`

---

## 🏠 CHAMBRE - 12 Endpoints

### 1. GET - Toutes les chambres
```
GET http://localhost:8081/chambre/retrieve-all-chambres
```

### 2. GET - Une chambre par ID
```
GET http://localhost:8081/chambre/retrieve-chambre/1
```

### 3. POST - Ajouter une chambre
```
POST http://localhost:8081/chambre/add-chambre
Content-Type: application/json

{
  "numeroChambre": 101,
  "typeC": "SIMPLE"
}
```

### 4. PUT - Modifier une chambre
```
PUT http://localhost:8081/chambre/update-chambre
Content-Type: application/json

{
  "idChambre": 1,
  "numeroChambre": 101,
  "typeC": "DOUBLE"
}
```

### 5. DELETE - Supprimer une chambre
```
DELETE http://localhost:8081/chambre/remove-chambre/1
```

### 6. GET - Chambres par type
```
GET http://localhost:8081/chambre/by-type/SIMPLE
GET http://localhost:8081/chambre/by-type/DOUBLE
GET http://localhost:8081/chambre/by-type/TRIPLE
```

### 7. GET - Chambres par bloc
```
GET http://localhost:8081/chambre/by-bloc/1
```

### 8. GET - Chambre par numéro
```
GET http://localhost:8081/chambre/by-numero/101
```

### 9. GET - Chambres par nom de bloc
```
GET http://localhost:8081/chambre/by-bloc-nom/BlocA
```

### 10. GET - Compter chambres par type et bloc
```
GET http://localhost:8081/chambre/count/SIMPLE/1
```

### 11. GET - Toutes les chambres en DTO
```
GET http://localhost:8081/chambre/dto/all
```

### 12. GET - Une chambre en DTO
```
GET http://localhost:8081/chambre/dto/1
```

---

## 🏢 BLOC - 11 Endpoints

### 1. GET - Tous les blocs
```
GET http://localhost:8081/bloc/retrieve-all-blocs
```

### 2. GET - Un bloc par ID
```
GET http://localhost:8081/bloc/retrieve-bloc/1
```

### 3. POST - Ajouter un bloc
```
POST http://localhost:8081/bloc/add-bloc
Content-Type: application/json

{
  "nomBloc": "BlocA",
  "capaciteBloc": 100
}
```

### 4. PUT - Modifier un bloc
```
PUT http://localhost:8081/bloc/update-bloc
Content-Type: application/json

{
  "idBloc": 1,
  "nomBloc": "BlocA",
  "capaciteBloc": 150
}
```

### 5. DELETE - Supprimer un bloc
```
DELETE http://localhost:8081/bloc/remove-bloc/1
```

### 6. GET - Bloc par nom
```
GET http://localhost:8081/bloc/by-nom/BlocA
```

### 7. GET - Blocs par capacité
```
GET http://localhost:8081/bloc/by-capacite/100
```

### 8. GET - Blocs par foyer
```
GET http://localhost:8081/bloc/by-foyer/1
```

### 9. GET - Blocs avec type de chambre
```
GET http://localhost:8081/bloc/with-chambre-type/SIMPLE
```

### 10. GET - Tous les blocs en DTO
```
GET http://localhost:8081/bloc/dto/all
```

### 11. GET - Un bloc en DTO
```
GET http://localhost:8081/bloc/dto/1
```

---

## 👨‍🎓 ETUDIANT - 12 Endpoints

### 1. GET - Tous les étudiants
```
GET http://localhost:8081/etudiant/retrieve-all-etudiants
```

### 2. GET - Un étudiant par ID
```
GET http://localhost:8081/etudiant/retrieve-etudiant/1
```

### 3. POST - Ajouter un étudiant
```
POST http://localhost:8081/etudiant/add-etudiant
Content-Type: application/json

{
  "nomEt": "Ben Ali",
  "prenomEt": "Ahmed",
  "cin": 12345678,
  "ecole": "ESPRIT",
  "dateNaissance": "2000-01-15"
}
```

### 4. PUT - Modifier un étudiant
```
PUT http://localhost:8081/etudiant/update-etudiant
Content-Type: application/json

{
  "idEtudiant": 1,
  "nomEt": "Ben Ali",
  "prenomEt": "Ahmed",
  "cin": 12345678,
  "ecole": "ESPRIT",
  "dateNaissance": "2000-01-15"
}
```

### 5. DELETE - Supprimer un étudiant
```
DELETE http://localhost:8081/etudiant/remove-etudiant/1
```

### 6. GET - Étudiant par CIN
```
GET http://localhost:8081/etudiant/by-cin/12345678
```

### 7. GET - Étudiants par nom et prénom
```
GET http://localhost:8081/etudiant/by-nom-prenom/BenAli/Ahmed
```

### 8. GET - Étudiants par école
```
GET http://localhost:8081/etudiant/by-ecole/ESPRIT
```

### 9. GET - Rechercher étudiants par nom
```
GET http://localhost:8081/etudiant/search/Ben
```

### 10. GET - Étudiants par réservation
```
GET http://localhost:8081/etudiant/by-reservation/RES-2024-001
```

### 11. GET - Tous les étudiants en DTO
```
GET http://localhost:8081/etudiant/dto/all
```

### 12. GET - Un étudiant en DTO
```
GET http://localhost:8081/etudiant/dto/1
```

---

## 📅 RESERVATION - 11 Endpoints

### 1. GET - Toutes les réservations
```
GET http://localhost:8081/reservation/retrieve-all-reservations
```

### 2. GET - Une réservation par ID
```
GET http://localhost:8081/reservation/retrieve-reservation/RES-2024-001
```

### 3. POST - Ajouter une réservation
```
POST http://localhost:8081/reservation/add-reservation
Content-Type: application/json

{
  "idReservation": "RES-2024-001",
  "anneeUniversitaire": "2024-01-01",
  "estValide": true
}
```

### 4. PUT - Modifier une réservation
```
PUT http://localhost:8081/reservation/update-reservation
Content-Type: application/json

{
  "idReservation": "RES-2024-001",
  "anneeUniversitaire": "2024-01-01",
  "estValide": false
}
```

### 5. DELETE - Supprimer une réservation
```
DELETE http://localhost:8081/reservation/remove-reservation/RES-2024-001
```

### 6. GET - Réservations valides
```
GET http://localhost:8081/reservation/by-valide/true
```

### 7. GET - Réservations invalides
```
GET http://localhost:8081/reservation/by-valide/false
```

### 8. GET - Réservations par année
```
GET http://localhost:8081/reservation/by-annee?annee=2024-01-01
```

### 9. GET - Réservations par période
```
GET http://localhost:8081/reservation/by-periode?debut=2024-01-01&fin=2024-12-31
```

### 10. GET - Réservations par CIN étudiant
```
GET http://localhost:8081/reservation/by-etudiant-cin/12345678
```

### 11. GET - Toutes les réservations en DTO
```
GET http://localhost:8081/reservation/dto/all
```

### 12. GET - Une réservation en DTO
```
GET http://localhost:8081/reservation/dto/RES-2024-001
```

---

## 🏛️ FOYER - 9 Endpoints

### 1. GET - Tous les foyers
```
GET http://localhost:8081/foyer/retrieve-all-foyers
```

### 2. GET - Un foyer par ID
```
GET http://localhost:8081/foyer/retrieve-foyer/1
```

### 3. POST - Ajouter un foyer
```
POST http://localhost:8081/foyer/add-foyer
Content-Type: application/json

{
  "nomFoyer": "FoyerA",
  "capaciteFoyer": 500
}
```

### 4. PUT - Modifier un foyer
```
PUT http://localhost:8081/foyer/update-foyer
Content-Type: application/json

{
  "idFoyer": 1,
  "nomFoyer": "FoyerA",
  "capaciteFoyer": 600
}
```

### 5. DELETE - Supprimer un foyer
```
DELETE http://localhost:8081/foyer/remove-foyer/1
```

### 6. GET - Foyer par nom
```
GET http://localhost:8081/foyer/by-nom/FoyerA
```

### 7. GET - Foyers par capacité
```
GET http://localhost:8081/foyer/by-capacite/500
```

### 8. GET - Foyers avec capacité (JPQL)
```
GET http://localhost:8081/foyer/with-capacite/500
```

### 9. GET - Foyers avec minimum de chambres
```
GET http://localhost:8081/foyer/with-min-chambres/10
```

---

## 🎓 UNIVERSITE - 8 Endpoints

### 1. GET - Toutes les universités
```
GET http://localhost:8081/universite/retrieve-all-universites
```

### 2. GET - Une université par ID
```
GET http://localhost:8081/universite/retrieve-universite/1
```

### 3. POST - Ajouter une université
```
POST http://localhost:8081/universite/add-universite
Content-Type: application/json

{
  "nomUniversite": "ESPRIT",
  "adresse": "Tunis"
}
```

### 4. PUT - Modifier une université
```
PUT http://localhost:8081/universite/update-universite
Content-Type: application/json

{
  "idUniversite": 1,
  "nomUniversite": "ESPRIT",
  "adresse": "Ariana"
}
```

### 5. DELETE - Supprimer une université
```
DELETE http://localhost:8081/universite/remove-universite/1
```

### 6. GET - Université par nom
```
GET http://localhost:8081/universite/by-nom/ESPRIT
```

### 7. GET - Universités par adresse
```
GET http://localhost:8081/universite/by-adresse/Tunis
```

### 8. GET - Rechercher universités
```
GET http://localhost:8081/universite/search/ESP
```

---

## 📊 Scénario de Test Complet

### Étape 1: Créer les données de base

#### 1.1 Créer une université
```
POST http://localhost:8081/universite/add-universite
{
  "nomUniversite": "ESPRIT",
  "adresse": "Tunis"
}
```

#### 1.2 Créer un foyer
```
POST http://localhost:8081/foyer/add-foyer
{
  "nomFoyer": "FoyerA",
  "capaciteFoyer": 500
}
```

#### 1.3 Créer un bloc
```
POST http://localhost:8081/bloc/add-bloc
{
  "nomBloc": "BlocA",
  "capaciteBloc": 100
}
```

#### 1.4 Créer des chambres
```
POST http://localhost:8081/chambre/add-chambre
{
  "numeroChambre": 101,
  "typeC": "SIMPLE"
}

POST http://localhost:8081/chambre/add-chambre
{
  "numeroChambre": 102,
  "typeC": "DOUBLE"
}

POST http://localhost:8081/chambre/add-chambre
{
  "numeroChambre": 103,
  "typeC": "TRIPLE"
}
```

#### 1.5 Créer des étudiants
```
POST http://localhost:8081/etudiant/add-etudiant
{
  "nomEt": "Ben Ali",
  "prenomEt": "Ahmed",
  "cin": 12345678,
  "ecole": "ESPRIT",
  "dateNaissance": "2000-01-15"
}

POST http://localhost:8081/etudiant/add-etudiant
{
  "nomEt": "Trabelsi",
  "prenomEt": "Fatma",
  "cin": 87654321,
  "ecole": "ESPRIT",
  "dateNaissance": "2001-03-20"
}
```

#### 1.6 Créer une réservation
```
POST http://localhost:8081/reservation/add-reservation
{
  "idReservation": "RES-2024-001",
  "anneeUniversitaire": "2024-01-01",
  "estValide": true
}
```

---

### Étape 2: Tester les requêtes JPQL

#### 2.1 Rechercher chambres par type
```
GET http://localhost:8081/chambre/by-type/SIMPLE
GET http://localhost:8081/chambre/by-type/DOUBLE
GET http://localhost:8081/chambre/by-type/TRIPLE
```

#### 2.2 Rechercher étudiants par école
```
GET http://localhost:8081/etudiant/by-ecole/ESPRIT
```

#### 2.3 Rechercher étudiants par nom (LIKE)
```
GET http://localhost:8081/etudiant/search/Ben
```

#### 2.4 Rechercher réservations valides
```
GET http://localhost:8081/reservation/by-valide/true
```

#### 2.5 Compter chambres par type et bloc
```
GET http://localhost:8081/chambre/count/SIMPLE/1
```

---

### Étape 3: Tester les DTOs

#### 3.1 Récupérer toutes les chambres en DTO
```
GET http://localhost:8081/chambre/dto/all
```

#### 3.2 Récupérer tous les blocs en DTO
```
GET http://localhost:8081/bloc/dto/all
```

#### 3.3 Récupérer tous les étudiants en DTO
```
GET http://localhost:8081/etudiant/dto/all
```

#### 3.4 Récupérer toutes les réservations en DTO
```
GET http://localhost:8081/reservation/dto/all
```

---

### Étape 4: Tester les modifications

#### 4.1 Modifier une chambre
```
PUT http://localhost:8081/chambre/update-chambre
{
  "idChambre": 1,
  "numeroChambre": 101,
  "typeC": "DOUBLE"
}
```

#### 4.2 Modifier un étudiant
```
PUT http://localhost:8081/etudiant/update-etudiant
{
  "idEtudiant": 1,
  "nomEt": "Ben Ali",
  "prenomEt": "Ahmed",
  "cin": 12345678,
  "ecole": "INSAT",
  "dateNaissance": "2000-01-15"
}
```

#### 4.3 Invalider une réservation
```
PUT http://localhost:8081/reservation/update-reservation
{
  "idReservation": "RES-2024-001",
  "anneeUniversitaire": "2024-01-01",
  "estValide": false
}
```

---

## 🎯 Tests Prioritaires (Quick Test)

### Test 1: Vérifier que l'API fonctionne
```
GET http://localhost:8081/chambre/retrieve-all-chambres
GET http://localhost:8081/bloc/retrieve-all-blocs
GET http://localhost:8081/etudiant/retrieve-all-etudiants
```

### Test 2: Tester les DTOs
```
GET http://localhost:8081/chambre/dto/all
GET http://localhost:8081/bloc/dto/all
GET http://localhost:8081/etudiant/dto/all
```

### Test 3: Tester les requêtes JPQL
```
GET http://localhost:8081/chambre/by-type/SIMPLE
GET http://localhost:8081/etudiant/by-ecole/ESPRIT
GET http://localhost:8081/reservation/by-valide/true
```

---

## 💡 Conseils Postman

### 1. Créer un Environment
- Variable: `baseUrl`
- Value: `http://localhost:8081`
- Utilisation: `{{baseUrl}}/chambre/retrieve-all-chambres`

### 2. Organiser en Collections
- Collection 1: CRUD Operations
- Collection 2: JPQL Queries
- Collection 3: DTO Endpoints

### 3. Sauvegarder les réponses
- Utilise les Tests pour valider les status codes
- Exemple: `pm.test("Status is 200", () => pm.response.to.have.status(200));`

---

## 📝 Notes Importantes

1. **Format des dates:** `yyyy-MM-dd` (ex: 2024-01-15)
2. **Types de chambre:** SIMPLE, DOUBLE, TRIPLE
3. **Content-Type:** Toujours `application/json` pour POST/PUT
4. **IDs:** Les IDs sont auto-générés sauf pour Reservation

---

## ✅ Checklist de Test

- [ ] Tous les GET fonctionnent
- [ ] Tous les POST créent des données
- [ ] Tous les PUT modifient correctement
- [ ] Tous les DELETE suppriment
- [ ] Les requêtes JPQL retournent les bons résultats
- [ ] Les DTOs ne contiennent pas de circular references
- [ ] Les recherches LIKE fonctionnent
- [ ] Les comptages sont corrects

---

**Total: 63+ Endpoints à tester! 🚀**
