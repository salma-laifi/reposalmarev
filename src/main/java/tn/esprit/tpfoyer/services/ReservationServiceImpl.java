package tn.esprit.tpfoyer.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.dto.ReservationDTO;
import tn.esprit.tpfoyer.entities.Reservation;
import tn.esprit.tpfoyer.repositories.ReservationRepository;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements IReservationService {
    
    private ReservationRepository reservationRepository;

    @Override
    public List<Reservation> retrieveAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation retrieveReservation(String idReservation) {
        return reservationRepository.findById(idReservation).orElse(null);
    }

    @Override
    public Reservation addReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void removeReservation(String idReservation) {
        reservationRepository.deleteById(idReservation);
    }

    @Override
    public List<Reservation> findReservationsByEstValide(boolean estValide) {
        return reservationRepository.findByEstValide(estValide);
    }

    @Override
    public List<Reservation> findReservationsByAnnee(Date annee) {
        return reservationRepository.findByAnneeUniversitaire(annee);
    }

    @Override
    public List<Reservation> findReservationsByPeriode(Date debut, Date fin) {
        return reservationRepository.findReservationsByPeriode(debut, fin);
    }

    @Override
    public List<Reservation> findReservationsByEtudiantCin(Long cin) {
        return reservationRepository.findReservationsByEtudiantCin(cin);
    }

    @Override
    public List<ReservationDTO> getAllReservationsDTO() {
        return reservationRepository.findAll()
                .stream()
                .map(reservation -> {
                    ReservationDTO dto = new ReservationDTO();
                    dto.setIdReservation(reservation.getIdReservation());
                    dto.setAnneeUniversitaire(reservation.getAnneeUniversitaire());
                    dto.setEstValide(reservation.getEstValide() != null && reservation.getEstValide());
                    if (reservation.getEtudiants() != null) {
                        List<String> noms = reservation.getEtudiants()
                                .stream()
                                .map(e -> e.getNomEt() + " " + e.getPrenomEt())
                                .collect(Collectors.toList());
                        dto.setNomsEtudiants(noms);
                    }
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public ReservationDTO getReservationDTOById(String idReservation) {
        Reservation reservation = reservationRepository.findById(idReservation).orElse(null);
        if (reservation == null) return null;
        
        ReservationDTO dto = new ReservationDTO();
        dto.setIdReservation(reservation.getIdReservation());
        dto.setAnneeUniversitaire(reservation.getAnneeUniversitaire());
        dto.setEstValide(reservation.getEstValide() != null && reservation.getEstValide());
        if (reservation.getEtudiants() != null) {
            List<String> noms = reservation.getEtudiants()
                    .stream()
                    .map(e -> e.getNomEt() + " " + e.getPrenomEt())
                    .collect(Collectors.toList());
            dto.setNomsEtudiants(noms);
        }
        return dto;
    }
}
