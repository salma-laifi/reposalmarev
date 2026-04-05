package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.dto.BlocDTO;
import tn.esprit.tpfoyer.entities.Bloc;
import tn.esprit.tpfoyer.entities.TypeChambre;

import java.util.List;

public interface IBlocService {
    
    List<Bloc> retrieveAllBlocs();
    
    Bloc retrieveBloc(Long idBloc);
    
    Bloc addBloc(Bloc bloc);
    
    Bloc updateBloc(Bloc bloc);
    
    void removeBloc(Long idBloc);
    
    // Méthodes JPQL
    Bloc findBlocByNom(String nomBloc);
    
    List<Bloc> findBlocsByCapaciteGreaterThan(Long capacite);
    
    List<Bloc> findBlocsByFoyer(Long idFoyer);
    
    List<Bloc> findBlocsWithChambreType(TypeChambre type);
    
    // Méthodes DTO
    List<BlocDTO> getAllBlocsDTO();
    
    BlocDTO getBlocDTOById(Long idBloc);
}
