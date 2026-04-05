package tn.esprit.tpfoyer.services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.dto.ChambreDTO;
import tn.esprit.tpfoyer.entities.Chambre;
import tn.esprit.tpfoyer.entities.TypeChambre;
import tn.esprit.tpfoyer.mapper.ChambreMapper;
import tn.esprit.tpfoyer.repositories.ChambreRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ChambreServiceImpl implements IChambreService {

    @Autowired
    private ChambreRepository chambreRepository;

    @Override
    public List<Chambre> retrieveAllChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre retrieveChambre(Long idChambre) {
        return chambreRepository.findById(idChambre).orElse(null);
    }

    @Override
    public Chambre addChambre(Chambre c) {
        return chambreRepository.save(c);
    }

    @Override
    public Chambre updateChambre(Chambre c) {
        return chambreRepository.save(c);
    }

    @Override
    public void removeChambre(Long idChambre) {
        chambreRepository.deleteById(idChambre);
    }

    @Override
    public List<Chambre> findChambresByType(TypeChambre type) {
        return chambreRepository.findByTypeC(type);
    }

    @Override
    public List<Chambre> findChambresByBloc(Long idBloc) {
        return chambreRepository.findByBlocIdBloc(idBloc);
    }

    @Override
    public Chambre findChambreByNumero(Long numeroChambre) {
        return chambreRepository.findChambreByNumeroChambre(numeroChambre);
    }

    @Override
    public List<Chambre> findChambresByBlocNom(String nomBloc) {
        return chambreRepository.findByBlocNomBloc(nomBloc);
    }

    @Override
    public int countChambresByTypeAndBloc(TypeChambre type, Long idBloc) {
        return chambreRepository.countByTypeCAndBlocIdBloc(type, idBloc);
    }

    @Override
    public List<ChambreDTO> getAllChambresDTO() {
        return chambreRepository.findAll()
                .stream()
                .map(ChambreMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ChambreDTO getChambreDTOById(Long idChambre) {
        Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
        return ChambreMapper.toDTO(chambre);
    }
}
