package tn.esprit.tpfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.tpfoyer.entities.Bloc;

import java.util.List;

@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long> {
    
    // Méthodes de requête dérivées
    Bloc findByNomBloc(String nomBloc);
    
    List<Bloc> findByCapaciteBlocGreaterThan(Long capacite);
    
    List<Bloc> findByFoyerIdFoyer(Long idFoyer);
    
    // Requêtes JPQL
    @Query("SELECT b FROM Bloc b WHERE b.capaciteBloc BETWEEN :min AND :max")
    List<Bloc> findBlocsByCapaciteRange(@Param("min") Long min, @Param("max") Long max);
    
    @Query("SELECT b FROM Bloc b JOIN b.chambres c WHERE c.typeC = :type")
    List<Bloc> findBlocsWithChambreType(@Param("type") tn.esprit.tpfoyer.entities.TypeChambre type);
}
