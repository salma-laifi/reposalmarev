package tn.esprit.tpfoyer.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.entities.Foyer;
import tn.esprit.tpfoyer.services.IFoyerService;

import java.util.List;

@RestController
@RequestMapping("/foyer")
public class FoyerRestController {
    
    @Autowired
    private IFoyerService foyerService;

    @GetMapping("/retrieve-all-foyers")
    public List<Foyer> getFoyers() {
        return foyerService.retrieveAllFoyers();
    }

    @GetMapping("/retrieve-foyer/{foyer-id}")
    public Foyer retrieveFoyer(@PathVariable("foyer-id") Long foyerId) {
        return foyerService.retrieveFoyer(foyerId);
    }

    @PostMapping("/add-foyer")
    public Foyer addFoyer(@RequestBody Foyer foyer) {
        return foyerService.addFoyer(foyer);
    }

    @PutMapping("/update-foyer")
    public Foyer updateFoyer(@RequestBody Foyer foyer) {
        return foyerService.updateFoyer(foyer);
    }

    @DeleteMapping("/remove-foyer/{foyer-id}")
    public void removeFoyer(@PathVariable("foyer-id") Long foyerId) {
        foyerService.removeFoyer(foyerId);
    }
    
    @GetMapping("/by-nom/{nom}")
    public Foyer getFoyerByNom(@PathVariable String nom) {
        return foyerService.findFoyerByNom(nom);
    }
    
    @GetMapping("/by-capacite/{capacite}")
    public List<Foyer> getFoyersByCapacite(@PathVariable Long capacite) {
        return foyerService.findFoyersByCapaciteGreaterThan(capacite);
    }
    
    @GetMapping("/with-capacite/{capacite}")
    public List<Foyer> getFoyersWithCapacite(@PathVariable Long capacite) {
        return foyerService.findFoyersWithCapacite(capacite);
    }
    
    @GetMapping("/with-min-chambres/{nbChambres}")
    public List<Foyer> getFoyersWithMinChambres(@PathVariable int nbChambres) {
        return foyerService.findFoyersWithMinChambres(nbChambres);
    }
}
