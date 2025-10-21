package ma.emsi.linahannouni.agenceimmo.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.emsi.linahannouni.agenceimmo.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppartementDto {

    private Long id;

    @NotBlank
    private String title;

    @Size(max=2000)
    private String description;

    private String address;

    @NotBlank String city;

    @Min(1)
    private Integer rooms;

    @Positive
    private Double rent;

    private Status status;

    private String urlPhoto;
}
