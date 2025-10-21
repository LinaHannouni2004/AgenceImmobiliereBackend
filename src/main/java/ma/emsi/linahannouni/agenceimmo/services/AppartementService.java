package ma.emsi.linahannouni.agenceimmo.services;

import ma.emsi.linahannouni.agenceimmo.dtos.AppartementDto;
import ma.emsi.linahannouni.agenceimmo.entities.Appartement;
import java.util.List;
public interface AppartementService {

    public List<AppartementDto> getAppartements();
    public AppartementDto getAppartement(Long id);
    public AppartementDto save(AppartementDto appartementDto);
    public AppartementDto update(Long id,AppartementDto appartementDto);
    public void deleteAppartement(Long id);


}
