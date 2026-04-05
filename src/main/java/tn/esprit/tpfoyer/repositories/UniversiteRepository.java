package tn.esprit.tpfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.tpfoyer.entities.Universite;

import java.util.List;

@Repository
public interface UniversiteRepository extends JpaRepository<Universite, Long> {
    
    // Méthodes de requête dérivées
    Universite findByNomUniversite(String nomUniversite);
    
    List<Universite> findByAdresse(String adresse);
    
    // Requêtes JPQL
    @Query("SELECT u FROM Universite u WHERE u.nomUniversite LIKE %:nom%")
    List<Universite> searchUniversitesByNom(@Param("nom") String nom);
}
