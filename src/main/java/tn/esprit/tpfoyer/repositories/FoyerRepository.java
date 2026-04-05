package tn.esprit.tpfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.tpfoyer.entities.Foyer;

import java.util.List;

@Repository
public interface FoyerRepository extends JpaRepository<Foyer, Long> {
    
    // Méthodes de requête dérivées
    Foyer findByNomFoyer(String nomFoyer);
    
    List<Foyer> findByCapaciteFoyerGreaterThan(Long capacite);
    
    // Requêtes JPQL
    @Query("SELECT f FROM Foyer f WHERE f.capaciteFoyer > :capacite")
    List<Foyer> findFoyersWithCapacite(@Param("capacite") Long capacite);
    
    @Query("SELECT f FROM Foyer f JOIN f.blocs b WHERE SIZE(b.chambres) > :nbChambres")
    List<Foyer> findFoyersWithMinChambres(@Param("nbChambres") int nbChambres);
}
