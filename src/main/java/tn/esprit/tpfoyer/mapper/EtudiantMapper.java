package tn.esprit.tpfoyer.mapper;

import tn.esprit.tpfoyer.dto.EtudiantDTO;
import tn.esprit.tpfoyer.entities.Etudiant;

/**
 * Mapper pour convertir entre Etudiant et EtudiantDTO
 */
public class EtudiantMapper {
    
    public static EtudiantDTO toDTO(Etudiant etudiant) {
        if (etudiant == null) {
            return null;
        }
        
        return new EtudiantDTO(
            etudiant.getIdEtudiant(),
            etudiant.getNomEt(),
            etudiant.getPrenomEt(),
            etudiant.getCin(),
            etudiant.getEcole(),
            etudiant.getDateNaissance()
        );
    }
    
    public static Etudiant toEntity(EtudiantDTO dto) {
        if (dto == null) {
            return null;
        }
        
        Etudiant etudiant = new Etudiant();
        etudiant.setIdEtudiant(dto.getIdEtudiant());
        etudiant.setNomEt(dto.getNomEt());
        etudiant.setPrenomEt(dto.getPrenomEt());
        etudiant.setCin(dto.getCin());
        etudiant.setEcole(dto.getEcole());
        etudiant.setDateNaissance(dto.getDateNaissance());
        
        return etudiant;
    }
}
