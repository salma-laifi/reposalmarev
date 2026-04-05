package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.dto.ReservationDTO;
import tn.esprit.tpfoyer.entities.Reservation;

import java.util.Date;
import java.util.List;

public interface IReservationService {
    
    List<Reservation> retrieveAllReservations();
    
    Reservation retrieveReservation(String idReservation);
    
    Reservation addReservation(Reservation reservation);
    
    Reservation updateReservation(Reservation reservation);
    
    void removeReservation(String idReservation);
    
    // Méthodes JPQL
    List<Reservation> findReservationsByEstValide(boolean estValide);
    
    List<Reservation> findReservationsByAnnee(Date annee);
    
    List<Reservation> findReservationsByPeriode(Date debut, Date fin);
    
    List<Reservation> findReservationsByEtudiantCin(Long cin);
    
    // Méthodes DTO
    List<ReservationDTO> getAllReservationsDTO();
    
    ReservationDTO getReservationDTOById(String idReservation);
}
