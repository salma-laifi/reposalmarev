package tn.esprit.tpfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.tpfoyer.entities.Reservation;

import java.util.Date;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {
    
    // Méthodes de requête dérivées
    List<Reservation> findByEstValide(boolean estValide);
    
    List<Reservation> findByAnneeUniversitaire(Date annee);
    
    // Requêtes JPQL
    @Query("SELECT r FROM Reservation r WHERE r.anneeUniversitaire BETWEEN :debut AND :fin")
    List<Reservation> findReservationsByPeriode(@Param("debut") Date debut, @Param("fin") Date fin);
    
    @Query("SELECT r FROM Reservation r JOIN r.etudiants e WHERE e.cin = :cin")
    List<Reservation> findReservationsByEtudiantCin(@Param("cin") Long cin);
}
