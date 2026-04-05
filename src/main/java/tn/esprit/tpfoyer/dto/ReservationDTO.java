package tn.esprit.tpfoyer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

/**
 * DTO pour transférer les données de Reservation
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    private String idReservation;
    private Date anneeUniversitaire;
    private boolean estValide;
    private List<String> nomsEtudiants;
    private Long numeroChambre;
}
