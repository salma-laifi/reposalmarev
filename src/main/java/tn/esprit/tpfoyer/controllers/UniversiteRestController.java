package tn.esprit.tpfoyer.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.entities.Universite;
import tn.esprit.tpfoyer.services.IUniversiteService;

import java.util.List;

@RestController
@RequestMapping("/universite")
public class UniversiteRestController {
    
    @Autowired
    private IUniversiteService universiteService;

    @GetMapping("/retrieve-all-universites")
    public List<Universite> getUniversites() {
        return universiteService.retrieveAllUniversites();
    }

    @GetMapping("/retrieve-universite/{universite-id}")
    public Universite retrieveUniversite(@PathVariable("universite-id") Long universiteId) {
        return universiteService.retrieveUniversite(universiteId);
    }

    @PostMapping("/add-universite")
    public Universite addUniversite(@RequestBody Universite universite) {
        return universiteService.addUniversite(universite);
    }

    @PutMapping("/update-universite")
    public Universite updateUniversite(@RequestBody Universite universite) {
        return universiteService.updateUniversite(universite);
    }

    @DeleteMapping("/remove-universite/{universite-id}")
    public void removeUniversite(@PathVariable("universite-id") Long universiteId) {
        universiteService.removeUniversite(universiteId);
    }
    
    @GetMapping("/by-nom/{nom}")
    public Universite getUniversiteByNom(@PathVariable String nom) {
        return universiteService.findUniversiteByNom(nom);
    }
    
    @GetMapping("/by-adresse/{adresse}")
    public List<Universite> getUniversitesByAdresse(@PathVariable String adresse) {
        return universiteService.findUniversitesByAdresse(adresse);
    }
    
    @GetMapping("/search/{nom}")
    public List<Universite> searchUniversites(@PathVariable String nom) {
        return universiteService.searchUniversitesByNom(nom);
    }
}
