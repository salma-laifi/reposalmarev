# Guide JPQL et DTO - Projet Foyer

## 📚 Séance 1: JPQL (Java Persistence Query Language)

### Qu'est-ce que JPQL?
JPQL est un langage de requête orienté objet pour interroger les entités JPA. Il ressemble à SQL mais travaille avec des objets Java au lieu de tables.

### Types de requêtes dans le projet:

#### 1. Derived Query Methods (Méthodes dérivées)
Spring Data JPA génère automatiquement les requêtes à partir du nom de la méthode.

**Exemples:**
```java
// Trouver par type de chambre
List<Chambre> findByTypeC(TypeChambre type);

// Trouver par ID de bloc
List<Chambre> findByBlocIdBloc(Long idBloc);

// Trouver par numéro de chambre
Chambre findChambreByNumeroChambre(Long numeroChambre);

// Trouver par nom de bloc
List<Chambre> findByBlocNomBloc(String nom);

// Compter par type et bloc
int countByTypeCAndBlocIdBloc(TypeChambre type, Long idBloc);
```

**Convention de nommage:**
- `findBy` + `NomAttribut` : recherche par attribut
- `countBy` : compte les résultats
- `And` : combine plusieurs critères
- Navigation: `BlocIdBloc` = bloc.idBloc (relation)

#### 2. Requêtes JPQL personnalisées avec @Query
Pour des requêtes plus complexes, on utilise l'annotation @Query.

**Exemples:**
```java
@Query("SELECT c FROM Chambre c WHERE c.typeC = :type AND c.bloc.capaciteBloc > :capacite")
List<Chambre> findChambresByTypeAndBlocCapacite(@Param("type") TypeChambre type, 
                                                 @Param("capacite") Long capacite);

@Query("SELECT c FROM Chambre c WHERE c.bloc.nomBloc LIKE %:nom%")
List<Chambre> searchChambresByBlocNom(@Param("nom") String nom);
```

**Points clés:**
- `SELECT c FROM Chambre c` : sélectionne l'entité Chambre (pas la table)
- `:type`, `:capacite` : paramètres nommés
- `@Param` : lie le paramètre de la méthode au paramètre JPQL
- `LIKE %:nom%` : recherche partielle

### Avantages de JPQL:
✅ Indépendant de la base de données
✅ Orienté objet (travaille avec des entités)
✅ Type-safe avec les paramètres
✅ Facile à maintenir

---

## 📦 Séance 2: DTO (Data Transfer Object)

### Qu'est-ce qu'un DTO?
Un DTO est un objet simple utilisé pour transférer des données entre les couches de l'application, sans logique métier ni relations complexes.

### Pourquoi utiliser des DTOs?

#### Problèmes sans DTO:
```java
// ❌ Retourner l'entité directement
@GetMapping("/chambres")
public List<Chambre> getChambres() {
    return chambreService.findAll(); // Peut causer des problèmes!
}
```

**Problèmes:**
1. **Lazy Loading Exception**: Les relations (@ManyToOne, @OneToMany) peuvent causer des erreurs
2. **Circular Reference**: Les relations bidirectionnelles créent des boucles infinies en JSON
3. **Exposition de données sensibles**: Toutes les données de l'entité sont exposées
4. **Performance**: Charge des données inutiles

#### Solution avec DTO:
```java
// ✅ Retourner un DTO
@GetMapping("/chambres/dto")
public List<ChambreDTO> getChambresDTO() {
    return chambreService.getAllChambresDTO(); // Propre et sûr!
}
```

### Structure d'un DTO:

```java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChambreDTO {
    private Long idChambre;
    private Long numeroChambre;
    private TypeChambre typeC;
    private String nomBloc;      // Au lieu de l'objet Bloc complet
    private Long idBloc;         // Juste l'ID
}
```

**Caractéristiques:**
- Pas d'annotations JPA (@Entity, @ManyToOne, etc.)
- Seulement les données nécessaires
- Pas de relations complexes
- Lombok pour réduire le code (@Data)

### Mapper: Conversion Entity ↔ DTO

```java
public class ChambreMapper {
    // Entity → DTO
    public static ChambreDTO toDTO(Chambre chambre) {
        ChambreDTO dto = new ChambreDTO();
        dto.setIdChambre(chambre.getIdChambre());
        dto.setNumeroChambre(chambre.getNumeroChambre());
        dto.setTypeC(chambre.getTypeC());
        
        if (chambre.getBloc() != null) {
            dto.setNomBloc(chambre.getBloc().getNomBloc());
            dto.setIdBloc(chambre.getBloc().getIdBloc());
        }
        
        return dto;
    }
    
    // DTO → Entity
    public static Chambre toEntity(ChambreDTO dto) {
        Chambre chambre = new Chambre();
        chambre.setIdChambre(dto.getIdChambre());
        chambre.setNumeroChambre(dto.getNumeroChambre());
        chambre.setTypeC(dto.getTypeC());
        return chambre;
    }
}
```

### Utilisation dans le Service:

```java
@Override
public List<ChambreDTO> getAllChambresDTO() {
    return chambreRepository.findAll()
            .stream()
            .map(ChambreMapper::toDTO)  // Conversion Entity → DTO
            .collect(Collectors.toList());
}
```

### Avantages des DTOs:
✅ Évite les problèmes de sérialisation JSON
✅ Contrôle précis des données exposées
✅ Meilleure performance (moins de données)
✅ Découplage entre la couche de persistance et l'API
✅ Facilite les tests

---

## 🧪 Tester les nouveaux endpoints

### Endpoints JPQL:
```bash
# Chambres par type
GET http://localhost:8081/chambre/by-type/SIMPLE

# Chambres par bloc
GET http://localhost:8081/chambre/by-bloc/1

# Chambre par numéro
GET http://localhost:8081/chambre/by-numero/101

# Chambres par nom de bloc
GET http://localhost:8081/chambre/by-bloc-nom/BlocA

# Compter chambres
GET http://localhost:8081/chambre/count/SIMPLE/1
```

### Endpoints DTO:
```bash
# Toutes les chambres en DTO
GET http://localhost:8081/chambre/dto/all

# Une chambre en DTO
GET http://localhost:8081/chambre/dto/1
```

---

## 📝 Résumé

### JPQL:
- Langage de requête orienté objet
- Deux approches: Derived Query Methods et @Query
- Permet des recherches personnalisées
- Indépendant de la base de données

### DTO:
- Objet de transfert de données
- Évite les problèmes de sérialisation
- Contrôle les données exposées
- Utilise des Mappers pour la conversion

### Architecture complète:
```
Controller → Service → Repository (JPQL) → Entity
    ↓          ↓
   DTO ← Mapper ← Entity
```

Bon courage! 🚀
