package tn.esprit.tpfoyer.mapper;

import tn.esprit.tpfoyer.dto.ChambreDTO;
import tn.esprit.tpfoyer.entities.Chambre;

/**
 * Mapper pour convertir entre Chambre et ChambreDTO
 */
public class ChambreMapper {
    
    public static ChambreDTO toDTO(Chambre chambre) {
        if (chambre == null) {
            return null;
        }
        
        ChambreDTO dto = new ChambreDTO();
        dto.setIdChambre(chambre.getIdChambre());
        dto.setNumeroChambre(chambre.getNumeroChambre());
        dto.setTypeC(chambre.getTypeC());
        
        if (chambre.getBloc() != null) {
            dto.setNomBloc(chambre.getBloc().getNomBloc());
            dto.setIdBloc(chambre.getBloc().getIdBloc());
        }
        
        return dto;
    }
    
    public static Chambre toEntity(ChambreDTO dto) {
        if (dto == null) {
            return null;
        }
        
        Chambre chambre = new Chambre();
        chambre.setIdChambre(dto.getIdChambre());
        chambre.setNumeroChambre(dto.getNumeroChambre());
        chambre.setTypeC(dto.getTypeC());
        
        return chambre;
    }
}
