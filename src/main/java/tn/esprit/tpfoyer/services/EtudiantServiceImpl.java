package tn.esprit.tpfoyer.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.dto.EtudiantDTO;
import tn.esprit.tpfoyer.entities.Etudiant;
import tn.esprit.tpfoyer.mapper.EtudiantMapper;
import tn.esprit.tpfoyer.repositories.EtudiantRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EtudiantServiceImpl implements IEtudiantService {
    
    private EtudiantRepository etudiantRepository;

    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return etudiantRepository.findAll();
    }

    @Override
    public Etudiant retrieveEtudiant(Long idEtudiant) {
        return etudiantRepository.findById(idEtudiant).orElse(null);
    }

    @Override
    public Etudiant addEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public Etudiant updateEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public void removeEtudiant(Long idEtudiant) {
        etudiantRepository.deleteById(idEtudiant);
    }

    @Override
    public Etudiant findEtudiantByCin(Long cin) {
        return etudiantRepository.findByCin(cin);
    }

    @Override
    public List<Etudiant> findEtudiantsByNomAndPrenom(String nom, String prenom) {
        return etudiantRepository.findByNomEtAndPrenomEt(nom, prenom);
    }

    @Override
    public List<Etudiant> findEtudiantsByEcole(String ecole) {
        return etudiantRepository.findByEcole(ecole);
    }

    @Override
    public List<Etudiant> searchEtudiantsByNom(String nom) {
        return etudiantRepository.searchEtudiantsByNom(nom);
    }

    @Override
    public List<Etudiant> findEtudiantsByReservation(String idReservation) {
        return etudiantRepository.findEtudiantsByReservation(idReservation);
    }

    @Override
    public List<EtudiantDTO> getAllEtudiantsDTO() {
        return etudiantRepository.findAll()
                .stream()
                .map(EtudiantMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EtudiantDTO getEtudiantDTOById(Long idEtudiant) {
        Etudiant etudiant = etudiantRepository.findById(idEtudiant).orElse(null);
        return EtudiantMapper.toDTO(etudiant);
    }
}
