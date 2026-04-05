package tn.esprit.tpfoyer.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.ReservationDTO;
import tn.esprit.tpfoyer.entities.Reservation;
import tn.esprit.tpfoyer.services.IReservationService;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/reservation")
public class ReservationRestController {
    
    @Autowired
    private IReservationService reservationService;

    @GetMapping("/retrieve-all-reservations")
    public List<Reservation> getReservations() {
        return reservationService.retrieveAllReservations();
    }

    @GetMapping("/retrieve-reservation/{reservation-id}")
    public Reservation retrieveReservation(@PathVariable("reservation-id") String reservationId) {
        return reservationService.retrieveReservation(reservationId);
    }

    @PostMapping("/add-reservation")
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }

    @PutMapping("/update-reservation")
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }

    @DeleteMapping("/remove-reservation/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") String reservationId) {
        reservationService.removeReservation(reservationId);
    }
    
    @GetMapping("/by-valide/{valide}")
    public List<Reservation> getReservationsByValide(@PathVariable boolean valide) {
        return reservationService.findReservationsByEstValide(valide);
    }
    
    @GetMapping("/by-annee")
    public List<Reservation> getReservationsByAnnee(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date annee) {
        return reservationService.findReservationsByAnnee(annee);
    }
    
    @GetMapping("/by-periode")
    public List<Reservation> getReservationsByPeriode(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date debut,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date fin) {
        return reservationService.findReservationsByPeriode(debut, fin);
    }
    
    @GetMapping("/by-etudiant-cin/{cin}")
    public List<Reservation> getReservationsByEtudiantCin(@PathVariable Long cin) {
        return reservationService.findReservationsByEtudiantCin(cin);
    }
    
    @GetMapping("/dto/all")
    public List<ReservationDTO> getAllReservationsDTO() {
        return reservationService.getAllReservationsDTO();
    }
    
    @GetMapping("/dto/{id}")
    public ReservationDTO getReservationDTOById(@PathVariable String id) {
        return reservationService.getReservationDTOById(id);
    }
}
