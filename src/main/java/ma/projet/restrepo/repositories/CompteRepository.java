package ma.projet.restrepo.repositories;

import ma.projet.restrepo.entities.Compte;
import ma.projet.restrepo.entities.TypeCompte;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

@RepositoryRestResource(path = "comptes", collectionResourceRel = "comptes", itemResourceRel = "compte")
public interface CompteRepository extends JpaRepository<Compte, Long> {
	 @RestResource(path = "/byType")
	 public List<Compte> findByType(@Param("t") TypeCompte type);
}