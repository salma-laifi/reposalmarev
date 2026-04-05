package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.dto.ChambreDTO;
import tn.esprit.tpfoyer.entities.Chambre;
import tn.esprit.tpfoyer.entities.TypeChambre;

import java.util.List;

public interface IChambreService {

    List<Chambre> retrieveAllChambres();

    Chambre retrieveChambre(Long idChambre);

    Chambre addChambre(Chambre c);

    Chambre updateChambre(Chambre c);

    void removeChambre(Long idChambre);
    
    // Nouvelles méthodes avec JPQL
    List<Chambre> findChambresByType(TypeChambre type);
    
    List<Chambre> findChambresByBloc(Long idBloc);
    
    Chambre findChambreByNumero(Long numeroChambre);
    
    List<Chambre> findChambresByBlocNom(String nomBloc);
    
    int countChambresByTypeAndBloc(TypeChambre type, Long idBloc);
    
    // Méthodes avec DTO
    List<ChambreDTO> getAllChambresDTO();
    
    ChambreDTO getChambreDTOById(Long idChambre);
}