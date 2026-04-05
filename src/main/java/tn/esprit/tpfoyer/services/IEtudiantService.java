package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.dto.EtudiantDTO;
import tn.esprit.tpfoyer.entities.Etudiant;

import java.util.List;

public interface IEtudiantService {
    
    List<Etudiant> retrieveAllEtudiants();
    
    Etudiant retrieveEtudiant(Long idEtudiant);
    
    Etudiant addEtudiant(Etudiant etudiant);
    
    Etudiant updateEtudiant(Etudiant etudiant);
    
    void removeEtudiant(Long idEtudiant);
    
    // Méthodes JPQL
    Etudiant findEtudiantByCin(Long cin);
    
    List<Etudiant> findEtudiantsByNomAndPrenom(String nom, String prenom);
    
    List<Etudiant> findEtudiantsByEcole(String ecole);
    
    List<Etudiant> searchEtudiantsByNom(String nom);
    
    List<Etudiant> findEtudiantsByReservation(String idReservation);
    
    // Méthodes DTO
    List<EtudiantDTO> getAllEtudiantsDTO();
    
    EtudiantDTO getEtudiantDTOById(Long idEtudiant);
}
