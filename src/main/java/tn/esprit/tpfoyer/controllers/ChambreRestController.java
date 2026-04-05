package tn.esprit.tpfoyer.controllers;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.ChambreDTO;
import tn.esprit.tpfoyer.entities.Chambre;
import tn.esprit.tpfoyer.entities.TypeChambre;
import tn.esprit.tpfoyer.services.IChambreService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/chambre")
public class ChambreRestController {
    @Autowired
    private IChambreService chambreService;

    @GetMapping("/retrieve-all-chambres")
    public List<Chambre> getChambres() {
        return chambreService.retrieveAllChambres();
    }

    @GetMapping("/retrieve-chambre/{chambre-id}")
    public Chambre retrieveChambre(@PathVariable("chambre-id") Long chambreId) {
        return chambreService.retrieveChambre(chambreId);
    }

    @PostMapping("/add-chambre")
    public Chambre addChambre(@RequestBody Chambre c) {
        return chambreService.addChambre(c);
    }

    @PutMapping("/update-chambre")
    public Chambre updateChambre(@RequestBody Chambre c) {
        return chambreService.updateChambre(c);
    }

    @DeleteMapping("/remove-chambre/{chambre-id}")
    public void removeChambre(@PathVariable("chambre-id") Long chambreId) {
        chambreService.removeChambre(chambreId);
    }
    
    // Nouveaux endpoints avec JPQL
    @GetMapping("/by-type/{type}")
    public List<Chambre> getChambresByType(@PathVariable TypeChambre type) {
        return chambreService.findChambresByType(type);
    }
    
    @GetMapping("/by-bloc/{idBloc}")
    public List<Chambre> getChambresByBloc(@PathVariable Long idBloc) {
        return chambreService.findChambresByBloc(idBloc);
    }
    
    @GetMapping("/by-numero/{numero}")
    public Chambre getChambreByNumero(@PathVariable Long numero) {
        return chambreService.findChambreByNumero(numero);
    }
    
    @GetMapping("/by-bloc-nom/{nomBloc}")
    public List<Chambre> getChambresByBlocNom(@PathVariable String nomBloc) {
        return chambreService.findChambresByBlocNom(nomBloc);
    }
    
    @GetMapping("/count/{type}/{idBloc}")
    public int countChambresByTypeAndBloc(@PathVariable TypeChambre type, @PathVariable Long idBloc) {
        return chambreService.countChambresByTypeAndBloc(type, idBloc);
    }
    
    // Endpoints avec DTO
    @GetMapping("/dto/all")
    public List<ChambreDTO> getAllChambresDTO() {
        return chambreService.getAllChambresDTO();
    }
    
    @GetMapping("/dto/{id}")
    public ChambreDTO getChambreDTOById(@PathVariable Long id) {
        return chambreService.getChambreDTOById(id);
    }
}
