package tn.esprit.tpfoyer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO pour transférer les données de Bloc
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlocDTO {
    private Long idBloc;
    private String nomBloc;
    private Long capaciteBloc;
    private String nomFoyer;
    private int nombreChambres;
}
