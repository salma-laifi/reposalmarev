package tn.esprit.tpfoyer.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.dto.BlocDTO;
import tn.esprit.tpfoyer.entities.Bloc;
import tn.esprit.tpfoyer.entities.TypeChambre;
import tn.esprit.tpfoyer.repositories.BlocRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class BlocServiceImpl implements IBlocService {
    
    private BlocRepository blocRepository;

    @Override
    public List<Bloc> retrieveAllBlocs() {
        return blocRepository.findAll();
    }

    @Override
    public Bloc retrieveBloc(Long idBloc) {
        return blocRepository.findById(idBloc).orElse(null);
    }

    @Override
    public Bloc addBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public Bloc updateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public void removeBloc(Long idBloc) {
        blocRepository.deleteById(idBloc);
    }

    @Override
    public Bloc findBlocByNom(String nomBloc) {
        return blocRepository.findByNomBloc(nomBloc);
    }

    @Override
    public List<Bloc> findBlocsByCapaciteGreaterThan(Long capacite) {
        return blocRepository.findByCapaciteBlocGreaterThan(capacite);
    }

    @Override
    public List<Bloc> findBlocsByFoyer(Long idFoyer) {
        return blocRepository.findByFoyerIdFoyer(idFoyer);
    }

    @Override
    public List<Bloc> findBlocsWithChambreType(TypeChambre type) {
        return blocRepository.findBlocsWithChambreType(type);
    }

    @Override
    public List<BlocDTO> getAllBlocsDTO() {
        return blocRepository.findAll()
                .stream()
                .map(bloc -> {
                    BlocDTO dto = new BlocDTO();
                    dto.setIdBloc(bloc.getIdBloc());
                    dto.setNomBloc(bloc.getNomBloc());
                    dto.setCapaciteBloc(bloc.getCapaciteBloc());
                    if (bloc.getFoyer() != null) {
                        dto.setNomFoyer(bloc.getFoyer().getNomFoyer());
                    }
                    if (bloc.getChambres() != null) {
                        dto.setNombreChambres(bloc.getChambres().size());
                    }
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public BlocDTO getBlocDTOById(Long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc).orElse(null);
        if (bloc == null) return null;
        
        BlocDTO dto = new BlocDTO();
        dto.setIdBloc(bloc.getIdBloc());
        dto.setNomBloc(bloc.getNomBloc());
        dto.setCapaciteBloc(bloc.getCapaciteBloc());
        if (bloc.getFoyer() != null) {
            dto.setNomFoyer(bloc.getFoyer().getNomFoyer());
        }
        if (bloc.getChambres() != null) {
            dto.setNombreChambres(bloc.getChambres().size());
        }
        return dto;
    }
}
