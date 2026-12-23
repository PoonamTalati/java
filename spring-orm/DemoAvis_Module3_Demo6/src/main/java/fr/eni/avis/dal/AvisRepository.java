package fr.eni.avis.dal;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;

import fr.eni.avis.bo.Avis;
import fr.eni.avis.bo.Cours;
import fr.eni.avis.bo.Formateur;
import fr.eni.avis.bo.Stagiaire;

public interface AvisRepository extends MongoRepository<Avis, String> {

	List<Avis> findByNoteCours(@Param("noteCours") int noteCours);
	List<Avis> findByNoteCoursGreaterThan(@Param("noteCours") int noteCours);
	List<Avis> findByNoteCoursLessThan(@Param("noteCours") int noteCours);
	
	List<Avis> findByStagiaire(@Param("stagiaire") Stagiaire stagiaire);
	List<Avis> findByFormateur(@Param("formateur") Formateur formateur);
	
	List<Avis> findByCours(@Param("Cours") Cours cours);
} 
