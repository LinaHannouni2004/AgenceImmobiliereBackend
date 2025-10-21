package ma.emsi.linahannouni.agenceimmo.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.emsi.linahannouni.agenceimmo.enums.Status;

import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "appartements")
public class Appartement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String title;


    @Column(length=2000)
    private String description;


    private String address;
    private String city;

    private Integer rooms;

    private Double rent;

    @Enumerated(EnumType.STRING)
    private Status status;

    private String urlPhoto;



}
