package fr.eni.gestionavis.dal;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;

import fr.eni.gestionavis.bo.Avis;

public interface AvisRepository extends MongoRepository<Avis, String>{

	List<Avis> findByNoteGreaterThan(@Param("note") int note);
	List<Avis> findByNoteLessThan(@Param("note") int note);
	
	List<Avis> findByNote(@Param("note") int note);
}
