package fr.eni.avis.dal;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.RestController;

import fr.eni.avis.bo.Avis;
import fr.eni.avis.bo.Cours;
import fr.eni.avis.bo.Formateur;
import fr.eni.avis.bo.Stagiaire;

@RepositoryRestResource(collectionResourceRel = "avis", path = "avis")
public interface AvisRepository extends MongoRepository<Avis, String> {

	List<Avis> findByNoteCours(@Param("noteCours") int noteCours);
	List<Avis> findByNoteCoursGreaterThan(@Param("noteCours") int noteCours);
	List<Avis> findByNoteCoursLessThan(@Param("noteCours") int noteCours);
	
	//List<Avis> findByStagiaire(@Param("stagiaire") Stagiaire stagiaire);
	List<Avis> findByStagiaireImmatriculation(@Param("immatriculation") String immatriculation);
	
	List<Avis> findByFormateurEmail(@Param("email") String email);

	
	List<Avis> findByCoursReference(@Param("reference") String reference);
} 
