# Exemples Pratiques - JPQL et DTO

## 🎯 Exemples de requêtes JPQL à tester

### 1. Dans ChambreRepository

```java
// Exemple 1: Trouver toutes les chambres SIMPLE
List<Chambre> chambresSimples = chambreRepository.findByTypeC(TypeChambre.SIMPLE);

// Exemple 2: Trouver les chambres d'un bloc spécifique
List<Chambre> chambresBloc1 = chambreRepository.findByBlocIdBloc(1L);

// Exemple 3: Trouver une chambre par son numéro
Chambre chambre101 = chambreRepository.findChambreByNumeroChambre(101L);

// Exemple 4: Rechercher par nom de bloc
List<Chambre> chambresA = chambreRepository.findByBlocNomBloc("BlocA");

// Exemple 5: Compter les chambres DOUBLE dans le bloc 2
int count = chambreRepository.countByTypeCAndBlocIdBloc(TypeChambre.DOUBLE, 2L);

// Exemple 6: Requête JPQL personnalisée
List<Chambre> chambres = chambreRepository.findChambresByTypeAndBlocCapacite(
    TypeChambre.TRIPLE, 
    50L
);
```

### 2. Dans BlocRepository

```java
// Trouver un bloc par nom
Bloc bloc = blocRepository.findByNomBloc("BlocA");

// Trouver les blocs avec capacité > 100
List<Bloc> grandsBlocs = blocRepository.findByCapaciteBlocGreaterThan(100L);

// Trouver les blocs d'un foyer
List<Bloc> blocsFoyer = blocRepository.findByFoyerIdFoyer(1L);

// Trouver les blocs avec des chambres SIMPLE
List<Bloc> blocs = blocRepository.findBlocsWithChambreType(TypeChambre.SIMPLE);
```

### 3. Dans EtudiantRepository

```java
// Trouver un étudiant par CIN
Etudiant etudiant = etudiantRepository.findByCin(12345678L);

// Rechercher par nom
List<Etudiant> etudiants = etudiantRepository.searchEtudiantsByNom("Ben");

// Trouver les étudiants d'une réservation
List<Etudiant> etudiants = etudiantRepository.findEtudiantsByReservation("RES-2024-001");
```

## 🔄 Exemples d'utilisation des DTOs

### Scénario 1: API REST qui retourne des chambres

**❌ Sans DTO (Problématique):**
```java
@GetMapping("/chambres")
public List<Chambre> getChambres() {
    return chambreRepository.findAll();
    // Problème: Peut causer LazyInitializationException
    // Problème: Circular reference avec Bloc
    // Problème: Expose toutes les données
}
```

**✅ Avec DTO (Solution):**
```java
@GetMapping("/chambres/dto")
public List<ChambreDTO> getChambresDTO() {
    return chambreService.getAllChambresDTO();
    // ✓ Pas de problème de lazy loading
    // ✓ Pas de circular reference
    // ✓ Seulement les données nécessaires
}
```

### Scénario 2: Afficher les chambres avec le nom du bloc

**Réponse JSON sans DTO:**
```json
{
  "idChambre": 1,
  "numeroChambre": 101,
  "typeC": "SIMPLE",
  "bloc": {
    "idBloc": 1,
    "nomBloc": "BlocA",
    "capaciteBloc": 100,
    "foyer": { ... },  // Trop de données!
    "chambres": [ ... ] // Circular reference!
  }
}
```

**Réponse JSON avec DTO:**
```json
{
  "idChambre": 1,
  "numeroChambre": 101,
  "typeC": "SIMPLE",
  "nomBloc": "BlocA",
  "idBloc": 1
}
```

### Scénario 3: Créer une réservation avec des étudiants

**DTO pour la création:**
```java
@Data
public class ReservationDTO {
    private String idReservation;
    private Date anneeUniversitaire;
    private boolean estValide;
    private List<String> nomsEtudiants;  // Juste les noms
    private Long numeroChambre;          // Juste le numéro
}
```

**Controller:**
```java
@PostMapping("/reservations")
public ReservationDTO createReservation(@RequestBody ReservationDTO dto) {
    // Le DTO simplifie la création
    Reservation reservation = reservationService.createFromDTO(dto);
    return ReservationMapper.toDTO(reservation);
}
```

## 🧪 Tests avec Postman/Curl

### Test 1: Récupérer toutes les chambres (DTO)
```bash
curl -X GET http://localhost:8081/chambre/dto/all
```

### Test 2: Récupérer les chambres SIMPLE
```bash
curl -X GET http://localhost:8081/chambre/by-type/SIMPLE
```

### Test 3: Récupérer une chambre par numéro
```bash
curl -X GET http://localhost:8081/chambre/by-numero/101
```

### Test 4: Compter les chambres
```bash
curl -X GET http://localhost:8081/chambre/count/DOUBLE/1
```

### Test 5: Ajouter une chambre
```bash
curl -X POST http://localhost:8081/chambre/add-chambre \
  -H "Content-Type: application/json" \
  -d '{
    "numeroChambre": 201,
    "typeC": "SIMPLE"
  }'
```

## 💡 Cas d'usage réels

### Cas 1: Dashboard administrateur
**Besoin:** Afficher le nombre de chambres par type dans chaque bloc

```java
// Service
public Map<String, Integer> getStatistiquesChambresByBloc(Long idBloc) {
    Map<String, Integer> stats = new HashMap<>();
    stats.put("SIMPLE", chambreRepository.countByTypeCAndBlocIdBloc(TypeChambre.SIMPLE, idBloc));
    stats.put("DOUBLE", chambreRepository.countByTypeCAndBlocIdBloc(TypeChambre.DOUBLE, idBloc));
    stats.put("TRIPLE", chambreRepository.countByTypeCAndBlocIdBloc(TypeChambre.TRIPLE, idBloc));
    return stats;
}
```

### Cas 2: Recherche de chambres disponibles
**Besoin:** Trouver les chambres d'un type spécifique dans un bloc donné

```java
// Repository
@Query("SELECT c FROM Chambre c WHERE c.typeC = :type AND c.bloc.idBloc = :idBloc " +
       "AND SIZE(c.reservations) < :maxReservations")
List<Chambre> findChambresDisponibles(@Param("type") TypeChambre type, 
                                       @Param("idBloc") Long idBloc,
                                       @Param("maxReservations") int maxReservations);
```

### Cas 3: Export de données
**Besoin:** Exporter la liste des chambres en format simplifié

```java
// Service
public List<ChambreDTO> exportChambres() {
    return chambreRepository.findAll()
        .stream()
        .map(ChambreMapper::toDTO)
        .collect(Collectors.toList());
}
```

## 📊 Comparaison des approches

| Critère | Sans JPQL/DTO | Avec JPQL/DTO |
|---------|---------------|---------------|
| Performance | ❌ Charge tout | ✅ Optimisé |
| Sécurité | ❌ Expose tout | ✅ Contrôlé |
| Maintenance | ❌ Difficile | ✅ Facile |
| Flexibilité | ❌ Limitée | ✅ Élevée |
| Problèmes JSON | ❌ Fréquents | ✅ Aucun |

## 🎓 Exercices pratiques

### Exercice 1: Créer une requête JPQL
Créer une méthode pour trouver tous les étudiants d'une école spécifique qui ont une réservation valide.

### Exercice 2: Créer un DTO
Créer un `BlocDTO` qui contient le nom du bloc, sa capacité, et le nombre de chambres.

### Exercice 3: Créer un endpoint
Créer un endpoint qui retourne les statistiques d'un foyer (nombre de blocs, nombre de chambres, etc.) en utilisant un DTO.

Bon travail! 🚀
