package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.entities.Foyer;

import java.util.List;

public interface IFoyerService {
    
    List<Foyer> retrieveAllFoyers();
    
    Foyer retrieveFoyer(Long idFoyer);
    
    Foyer addFoyer(Foyer foyer);
    
    Foyer updateFoyer(Foyer foyer);
    
    void removeFoyer(Long idFoyer);
    
    // Méthodes JPQL
    Foyer findFoyerByNom(String nomFoyer);
    
    List<Foyer> findFoyersByCapaciteGreaterThan(Long capacite);
    
    List<Foyer> findFoyersWithCapacite(Long capacite);
    
    List<Foyer> findFoyersWithMinChambres(int nbChambres);
}
