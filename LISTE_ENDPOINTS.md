# 📋 Liste Complète des Endpoints - API Foyer

## Base URL: `http://localhost:8081`

---

## 🏠 CHAMBRE - `/chambre`

### CRUD Operations
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/chambre/retrieve-all-chambres` | Récupérer toutes les chambres |
| GET | `/chambre/retrieve-chambre/{id}` | Récupérer une chambre par ID |
| POST | `/chambre/add-chambre` | Ajouter une nouvelle chambre |
| PUT | `/chambre/update-chambre` | Modifier une chambre |
| DELETE | `/chambre/remove-chambre/{id}` | Supprimer une chambre |

### JPQL Queries
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/chambre/by-type/{type}` | Chambres par type (SIMPLE, DOUBLE, TRIPLE) |
| GET | `/chambre/by-bloc/{idBloc}` | Chambres d'un bloc spécifique |
| GET | `/chambre/by-numero/{numero}` | Chambre par numéro |
| GET | `/chambre/by-bloc-nom/{nomBloc}` | Chambres par nom de bloc |
| GET | `/chambre/count/{type}/{idBloc}` | Compter chambres par type et bloc |

### DTO Endpoints
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/chambre/dto/all` | Toutes les chambres en DTO |
| GET | `/chambre/dto/{id}` | Une chambre en DTO |

**Exemples:**
```bash
GET http://localhost:8081/chambre/retrieve-all-chambres
GET http://localhost:8081/chambre/by-type/SIMPLE
GET http://localhost:8081/chambre/dto/all
```

---

## 🏢 BLOC - `/bloc`

### CRUD Operations
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/bloc/retrieve-all-blocs` | Récupérer tous les blocs |
| GET | `/bloc/retrieve-bloc/{id}` | Récupérer un bloc par ID |
| POST | `/bloc/add-bloc` | Ajouter un nouveau bloc |
| PUT | `/bloc/update-bloc` | Modifier un bloc |
| DELETE | `/bloc/remove-bloc/{id}` | Supprimer un bloc |

### JPQL Queries
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/bloc/by-nom/{nom}` | Bloc par nom |
| GET | `/bloc/by-capacite/{capacite}` | Blocs avec capacité > X |
| GET | `/bloc/by-foyer/{idFoyer}` | Blocs d'un foyer |
| GET | `/bloc/with-chambre-type/{type}` | Blocs contenant un type de chambre |

### DTO Endpoints
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/bloc/dto/all` | Tous les blocs en DTO |
| GET | `/bloc/dto/{id}` | Un bloc en DTO |

**Exemples:**
```bash
GET http://localhost:8081/bloc/retrieve-all-blocs
GET http://localhost:8081/bloc/by-nom/BlocA
GET http://localhost:8081/bloc/dto/all
```

---

## 👨‍🎓 ETUDIANT - `/etudiant`

### CRUD Operations
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/etudiant/retrieve-all-etudiants` | Récupérer tous les étudiants |
| GET | `/etudiant/retrieve-etudiant/{id}` | Récupérer un étudiant par ID |
| POST | `/etudiant/add-etudiant` | Ajouter un nouvel étudiant |
| PUT | `/etudiant/update-etudiant` | Modifier un étudiant |
| DELETE | `/etudiant/remove-etudiant/{id}` | Supprimer un étudiant |

### JPQL Queries
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/etudiant/by-cin/{cin}` | Étudiant par CIN |
| GET | `/etudiant/by-nom-prenom/{nom}/{prenom}` | Étudiants par nom et prénom |
| GET | `/etudiant/by-ecole/{ecole}` | Étudiants d'une école |
| GET | `/etudiant/search/{nom}` | Rechercher étudiants par nom (LIKE) |
| GET | `/etudiant/by-reservation/{idReservation}` | Étudiants d'une réservation |

### DTO Endpoints
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/etudiant/dto/all` | Tous les étudiants en DTO |
| GET | `/etudiant/dto/{id}` | Un étudiant en DTO |

**Exemples:**
```bash
GET http://localhost:8081/etudiant/retrieve-all-etudiants
GET http://localhost:8081/etudiant/by-cin/12345678
GET http://localhost:8081/etudiant/by-ecole/ESPRIT
GET http://localhost:8081/etudiant/dto/all
```

---

## 📅 RESERVATION - `/reservation`

### CRUD Operations
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/reservation/retrieve-all-reservations` | Récupérer toutes les réservations |
| GET | `/reservation/retrieve-reservation/{id}` | Récupérer une réservation par ID |
| POST | `/reservation/add-reservation` | Ajouter une nouvelle réservation |
| PUT | `/reservation/update-reservation` | Modifier une réservation |
| DELETE | `/reservation/remove-reservation/{id}` | Supprimer une réservation |

### JPQL Queries
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/reservation/by-valide/{valide}` | Réservations valides (true) ou invalides (false) |
| GET | `/reservation/by-annee?annee=2024-01-01` | Réservations par année |
| GET | `/reservation/by-periode?debut=2024-01-01&fin=2024-12-31` | Réservations par période |
| GET | `/reservation/by-etudiant-cin/{cin}` | Réservations d'un étudiant (par CIN) |

### DTO Endpoints
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/reservation/dto/all` | Toutes les réservations en DTO |
| GET | `/reservation/dto/{id}` | Une réservation en DTO |

**Exemples:**
```bash
GET http://localhost:8081/reservation/retrieve-all-reservations
GET http://localhost:8081/reservation/by-valide/true
GET http://localhost:8081/reservation/by-annee?annee=2024-01-01
GET http://localhost:8081/reservation/dto/all
```

---

## 🏛️ FOYER - `/foyer`

### CRUD Operations
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/foyer/retrieve-all-foyers` | Récupérer tous les foyers |
| GET | `/foyer/retrieve-foyer/{id}` | Récupérer un foyer par ID |
| POST | `/foyer/add-foyer` | Ajouter un nouveau foyer |
| PUT | `/foyer/update-foyer` | Modifier un foyer |
| DELETE | `/foyer/remove-foyer/{id}` | Supprimer un foyer |

### JPQL Queries
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/foyer/by-nom/{nom}` | Foyer par nom |
| GET | `/foyer/by-capacite/{capacite}` | Foyers avec capacité > X |
| GET | `/foyer/with-capacite/{capacite}` | Foyers avec capacité (JPQL) |
| GET | `/foyer/with-min-chambres/{nbChambres}` | Foyers avec minimum de chambres |

**Exemples:**
```bash
GET http://localhost:8081/foyer/retrieve-all-foyers
GET http://localhost:8081/foyer/by-nom/FoyerA
GET http://localhost:8081/foyer/by-capacite/500
```

---

## 🎓 UNIVERSITE - `/universite`

### CRUD Operations
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/universite/retrieve-all-universites` | Récupérer toutes les universités |
| GET | `/universite/retrieve-universite/{id}` | Récupérer une université par ID |
| POST | `/universite/add-universite` | Ajouter une nouvelle université |
| PUT | `/universite/update-universite` | Modifier une université |
| DELETE | `/universite/remove-universite/{id}` | Supprimer une université |

### JPQL Queries
| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/universite/by-nom/{nom}` | Université par nom exact |
| GET | `/universite/by-adresse/{adresse}` | Universités par adresse |
| GET | `/universite/search/{nom}` | Rechercher universités par nom (LIKE) |

**Exemples:**
```bash
GET http://localhost:8081/universite/retrieve-all-universites
GET http://localhost:8081/universite/by-nom/ESPRIT
GET http://localhost:8081/universite/search/ESP
```

---

## 📊 Statistiques

### Total des endpoints: 65+

| Entité | CRUD | JPQL | DTO | Total |
|--------|------|------|-----|-------|
| Chambre | 5 | 5 | 2 | 12 |
| Bloc | 5 | 4 | 2 | 11 |
| Etudiant | 5 | 5 | 2 | 12 |
| Reservation | 5 | 4 | 2 | 11 |
| Foyer | 5 | 4 | 0 | 9 |
| Universite | 5 | 3 | 0 | 8 |
| **TOTAL** | **30** | **25** | **8** | **63** |

---

## 🧪 Exemples de requêtes POST

### Ajouter une Chambre
```json
POST http://localhost:8081/chambre/add-chambre
Content-Type: application/json

{
  "numeroChambre": 201,
  "typeC": "SIMPLE"
}
```

### Ajouter un Étudiant
```json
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

### Ajouter un Bloc
```json
POST http://localhost:8081/bloc/add-bloc
Content-Type: application/json

{
  "nomBloc": "BlocA",
  "capaciteBloc": 100
}
```

---

## 🔍 Types de Chambre disponibles

- `SIMPLE` - Chambre simple
- `DOUBLE` - Chambre double
- `TRIPLE` - Chambre triple

---

## 📝 Notes importantes

1. **Format des dates:** `yyyy-MM-dd` (ex: 2024-01-15)
2. **Port:** 8081
3. **Base de données:** MariaDB sur localhost:3306
4. **Nom de la base:** foyer-1alt

---

## 🚀 Test rapide

Pour vérifier que l'API fonctionne:
```bash
curl http://localhost:8081/chambre/retrieve-all-chambres
curl http://localhost:8081/bloc/retrieve-all-blocs
curl http://localhost:8081/etudiant/retrieve-all-etudiants
```

---

**Dernière mise à jour:** Avril 2026
