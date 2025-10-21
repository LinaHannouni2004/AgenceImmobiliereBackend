package ma.emsi.linahannouni.agenceimmo.services;

import jakarta.transaction.Transactional;
import ma.emsi.linahannouni.agenceimmo.dtos.AppartementDto;
import ma.emsi.linahannouni.agenceimmo.entities.Appartement;
import ma.emsi.linahannouni.agenceimmo.mappers.AppartementMapper;
import ma.emsi.linahannouni.agenceimmo.repositories.AppartementRepositories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Collectors;

@Service
@Transactional
public class AppartementServiceImpl implements AppartementService {

    @Autowired
    private AppartementMapper appartementMapper;
    @Autowired
    private AppartementRepositories appartementRepositories;





    @Override
    public List<AppartementDto> getAppartements() {
    List<Appartement> appartements = appartementRepositories.findAll();

    List<AppartementDto> dtos = appartements.stream()
                .map(a -> appartementMapper.toDto(a))
                .collect(Collectors.toList());

return dtos;
    }



    @Override
    public AppartementDto getAppartement(Long id) {

        Appartement appartement= appartementRepositories.findById(id).orElseThrow(() -> new RuntimeException("Appartement non trouvée"));

        return  appartementMapper.toDto(appartement);

    }

    @Override
    public AppartementDto save(AppartementDto appartementDto) {
       Appartement appartement= appartementMapper.toEntity(appartementDto);
       appartementRepositories.save(appartement);
       return appartementMapper.toDto(appartement);
    }

    @Override
    public AppartementDto update(Long id,AppartementDto appartementDto) {

        Appartement appartement= appartementRepositories.findById(id).orElseThrow(()->new RuntimeException("Appartement non trouvée"));
        appartementMapper.updateEntityFromDto(appartementDto, appartement);
        Appartement app=appartementRepositories.save(appartement);
        return appartementMapper.toDto(app);

    }

    @Override
    public void deleteAppartement(Long id) {

        appartementRepositories.deleteById(id);
    }
}
