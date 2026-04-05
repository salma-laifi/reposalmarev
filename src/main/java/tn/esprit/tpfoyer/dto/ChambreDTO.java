package tn.esprit.tpfoyer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.tpfoyer.entities.TypeChambre;

/**
 * DTO pour transférer les données de Chambre sans les relations complexes
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChambreDTO {
    private Long idChambre;
    private Long numeroChambre;
    private TypeChambre typeC;
    private String nomBloc;
    private Long idBloc;
}
