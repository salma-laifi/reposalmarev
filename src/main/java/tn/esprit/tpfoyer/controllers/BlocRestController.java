package tn.esprit.tpfoyer.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.BlocDTO;
import tn.esprit.tpfoyer.entities.Bloc;
import tn.esprit.tpfoyer.entities.TypeChambre;
import tn.esprit.tpfoyer.services.IBlocService;

import java.util.List;

@RestController
@RequestMapping("/bloc")
public class BlocRestController {
    
    @Autowired
    private IBlocService blocService;

    @GetMapping("/retrieve-all-blocs")
    public List<Bloc> getBlocs() {
        return blocService.retrieveAllBlocs();
    }

    @GetMapping("/retrieve-bloc/{bloc-id}")
    public Bloc retrieveBloc(@PathVariable("bloc-id") Long blocId) {
        return blocService.retrieveBloc(blocId);
    }

    @PostMapping("/add-bloc")
    public Bloc addBloc(@RequestBody Bloc bloc) {
        return blocService.addBloc(bloc);
    }

    @PutMapping("/update-bloc")
    public Bloc updateBloc(@RequestBody Bloc bloc) {
        return blocService.updateBloc(bloc);
    }

    @DeleteMapping("/remove-bloc/{bloc-id}")
    public void removeBloc(@PathVariable("bloc-id") Long blocId) {
        blocService.removeBloc(blocId);
    }
    
    @GetMapping("/by-nom/{nom}")
    public Bloc getBlocByNom(@PathVariable String nom) {
        return blocService.findBlocByNom(nom);
    }
    
    @GetMapping("/by-capacite/{capacite}")
    public List<Bloc> getBlocsByCapacite(@PathVariable Long capacite) {
        return blocService.findBlocsByCapaciteGreaterThan(capacite);
    }
    
    @GetMapping("/by-foyer/{idFoyer}")
    public List<Bloc> getBlocsByFoyer(@PathVariable Long idFoyer) {
        return blocService.findBlocsByFoyer(idFoyer);
    }
    
    @GetMapping("/with-chambre-type/{type}")
    public List<Bloc> getBlocsWithChambreType(@PathVariable TypeChambre type) {
        return blocService.findBlocsWithChambreType(type);
    }
    
    @GetMapping("/dto/all")
    public List<BlocDTO> getAllBlocsDTO() {
        return blocService.getAllBlocsDTO();
    }
    
    @GetMapping("/dto/{id}")
    public BlocDTO getBlocDTOById(@PathVariable Long id) {
        return blocService.getBlocDTOById(id);
    }
}
