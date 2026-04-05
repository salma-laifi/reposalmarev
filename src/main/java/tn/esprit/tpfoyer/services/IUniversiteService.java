package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.entities.Universite;

import java.util.List;

public interface IUniversiteService {
    
    List<Universite> retrieveAllUniversites();
    
    Universite retrieveUniversite(Long idUniversite);
    
    Universite addUniversite(Universite universite);
    
    Universite updateUniversite(Universite universite);
    
    void removeUniversite(Long idUniversite);
    
    // Méthodes JPQL
    Universite findUniversiteByNom(String nomUniversite);
    
    List<Universite> findUniversitesByAdresse(String adresse);
    
    List<Universite> searchUniversitesByNom(String nom);
}
