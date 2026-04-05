package tn.esprit.tpfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.tpfoyer.entities.Chambre;
import tn.esprit.tpfoyer.entities.TypeChambre;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    
    // Méthodes de requête dérivées (Derived Query Methods)
    List<Chambre> findByTypeC(TypeChambre type);
    
    List<Chambre> findByBlocIdBloc(Long idBloc);
    
    Chambre findChambreByNumeroChambre(Long numeroChambre);
    
    List<Chambre> findByNumeroChambreAndTypeC(Long numeroChambre, TypeChambre type);
    
    List<Chambre> findByBlocNomBloc(String nom);
    
    int countByTypeCAndBlocIdBloc(TypeChambre type, Long idBloc);
    
    // Requêtes JPQL personnalisées
    @Query("SELECT c FROM Chambre c WHERE c.typeC = :type AND c.bloc.capaciteBloc > :capacite")
    List<Chambre> findChambresByTypeAndBlocCapacite(@Param("type") TypeChambre type, @Param("capacite") Long capacite);
    
    @Query("SELECT c FROM Chambre c WHERE c.bloc.nomBloc LIKE %:nom%")
    List<Chambre> searchChambresByBlocNom(@Param("nom") String nom);
    
    @Query("SELECT COUNT(c) FROM Chambre c WHERE c.bloc.idBloc = :idBloc")
    Long countChambresByBloc(@Param("idBloc") Long idBloc);
}