package ma.emsi.linahannouni.agenceimmo.repositories;

import ma.emsi.linahannouni.agenceimmo.entities.Appartement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;


// @RepositoryRestResource  générer automatiquement une API REST

public interface AppartementRepositories extends JpaRepository<Appartement, Long> {

}
