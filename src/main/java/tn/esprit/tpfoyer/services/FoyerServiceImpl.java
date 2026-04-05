package tn.esprit.tpfoyer.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.entities.Foyer;
import tn.esprit.tpfoyer.repositories.FoyerRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class FoyerServiceImpl implements IFoyerService {
    
    private FoyerRepository foyerRepository;

    @Override
    public List<Foyer> retrieveAllFoyers() {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer retrieveFoyer(Long idFoyer) {
        return foyerRepository.findById(idFoyer).orElse(null);
    }

    @Override
    public Foyer addFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public Foyer updateFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public void removeFoyer(Long idFoyer) {
        foyerRepository.deleteById(idFoyer);
    }

    @Override
    public Foyer findFoyerByNom(String nomFoyer) {
        return foyerRepository.findByNomFoyer(nomFoyer);
    }

    @Override
    public List<Foyer> findFoyersByCapaciteGreaterThan(Long capacite) {
        return foyerRepository.findByCapaciteFoyerGreaterThan(capacite);
    }

    @Override
    public List<Foyer> findFoyersWithCapacite(Long capacite) {
        return foyerRepository.findFoyersWithCapacite(capacite);
    }

    @Override
    public List<Foyer> findFoyersWithMinChambres(int nbChambres) {
        return foyerRepository.findFoyersWithMinChambres(nbChambres);
    }
}
