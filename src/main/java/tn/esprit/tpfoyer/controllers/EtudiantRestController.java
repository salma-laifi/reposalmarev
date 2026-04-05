package tn.esprit.tpfoyer.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.EtudiantDTO;
import tn.esprit.tpfoyer.entities.Etudiant;
import tn.esprit.tpfoyer.services.IEtudiantService;

import java.util.List;

@RestController
@RequestMapping("/etudiant")
public class EtudiantRestController {
    
    @Autowired
    private IEtudiantService etudiantService;

    @GetMapping("/retrieve-all-etudiants")
    public List<Etudiant> getEtudiants() {
        return etudiantService.retrieveAllEtudiants();
    }

    @GetMapping("/retrieve-etudiant/{etudiant-id}")
    public Etudiant retrieveEtudiant(@PathVariable("etudiant-id") Long etudiantId) {
        return etudiantService.retrieveEtudiant(etudiantId);
    }

    @PostMapping("/add-etudiant")
    public Etudiant addEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.addEtudiant(etudiant);
    }

    @PutMapping("/update-etudiant")
    public Etudiant updateEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.updateEtudiant(etudiant);
    }

    @DeleteMapping("/remove-etudiant/{etudiant-id}")
    public void removeEtudiant(@PathVariable("etudiant-id") Long etudiantId) {
        etudiantService.removeEtudiant(etudiantId);
    }
    
    @GetMapping("/by-cin/{cin}")
    public Etudiant getEtudiantByCin(@PathVariable Long cin) {
        return etudiantService.findEtudiantByCin(cin);
    }
    
    @GetMapping("/by-nom-prenom/{nom}/{prenom}")
    public List<Etudiant> getEtudiantsByNomPrenom(@PathVariable String nom, @PathVariable String prenom) {
        return etudiantService.findEtudiantsByNomAndPrenom(nom, prenom);
    }
    
    @GetMapping("/by-ecole/{ecole}")
    public List<Etudiant> getEtudiantsByEcole(@PathVariable String ecole) {
        return etudiantService.findEtudiantsByEcole(ecole);
    }
    
    @GetMapping("/search/{nom}")
    public List<Etudiant> searchEtudiants(@PathVariable String nom) {
        return etudiantService.searchEtudiantsByNom(nom);
    }
    
    @GetMapping("/by-reservation/{idReservation}")
    public List<Etudiant> getEtudiantsByReservation(@PathVariable String idReservation) {
        return etudiantService.findEtudiantsByReservation(idReservation);
    }
    
    @GetMapping("/dto/all")
    public List<EtudiantDTO> getAllEtudiantsDTO() {
        return etudiantService.getAllEtudiantsDTO();
    }
    
    @GetMapping("/dto/{id}")
    public EtudiantDTO getEtudiantDTOById(@PathVariable Long id) {
        return etudiantService.getEtudiantDTOById(id);
    }
}
