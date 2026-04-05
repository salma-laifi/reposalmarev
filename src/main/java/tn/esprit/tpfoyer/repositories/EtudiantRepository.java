package tn.esprit.tpfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.tpfoyer.entities.Etudiant;

import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    
    // Méthodes de requête dérivées
    Etudiant findByCin(Long cin);
    
    List<Etudiant> findByNomEtAndPrenomEt(String nom, String prenom);
    
    List<Etudiant> findByEcole(String ecole);
    
    // Requêtes JPQL
    @Query("SELECT e FROM Etudiant e WHERE e.nomEt LIKE %:nom%")
    List<Etudiant> searchEtudiantsByNom(@Param("nom") String nom);
    
    @Query("SELECT e FROM Etudiant e JOIN e.reservations r WHERE r.idReservation = :idRes")
    List<Etudiant> findEtudiantsByReservation(@Param("idRes") String idRes);
}
