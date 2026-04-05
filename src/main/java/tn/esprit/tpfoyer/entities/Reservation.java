package tn.esprit.tpfoyer.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"chambre", "etudiants"})
public class Reservation implements Serializable {

    @Id
    private String idReservation;

    @Temporal(TemporalType.DATE)
    private Date anneeUniversitaire;

    private Boolean estValide;

    @ManyToOne
    @JsonIgnore
    private Chambre chambre;

    @ManyToMany(mappedBy = "reservations", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<Etudiant> etudiants;
}