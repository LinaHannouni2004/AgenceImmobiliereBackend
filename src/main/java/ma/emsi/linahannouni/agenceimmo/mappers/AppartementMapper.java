package ma.emsi.linahannouni.agenceimmo.mappers;


import ma.emsi.linahannouni.agenceimmo.dtos.AppartementDto;
import ma.emsi.linahannouni.agenceimmo.entities.Appartement;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AppartementMapper {

    private ModelMapper modelMapper;

    public AppartementMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }




public AppartementDto toDto(Appartement appartement){
    if (appartement == null) {
        return null;
    }

    return this.modelMapper.map(appartement, AppartementDto.class);
}

public Appartement toEntity(AppartementDto appartementDto){
    if (appartementDto == null) {
        return null;
    }
    return this.modelMapper.map(appartementDto, Appartement.class);
}

    public void updateEntityFromDto(AppartementDto dto, Appartement entity) {
        if (dto == null || entity == null) return;

        if (dto.getTitle() != null) entity.setTitle(dto.getTitle());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if (dto.getAddress() != null) entity.setAddress(dto.getAddress());
        if (dto.getCity() != null) entity.setCity(dto.getCity());
        if (dto.getRooms() != null) entity.setRooms(dto.getRooms());
        if (dto.getRent() != null) entity.setRent(dto.getRent());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        if (dto.getUrlPhoto() != null) entity.setUrlPhoto(dto.getUrlPhoto());
    }
}
