package fr.eni.gestionavis.dal;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;

import fr.eni.gestionavis.bo.Avis;

@RepositoryRestResource(collectionResourceRel = "avis",path = "avis")
public interface AvisRepository extends MongoRepository<Avis, String>{

	List<Avis> findByNoteGreaterThan(@Param("note") int note);
	List<Avis> findByNoteLessThan(@Param("note") int note);
	List<Avis> findByClientQuantiteCommandeeGreaterThan(@Param("qunatity") int qunatity);
	List<Avis> findByClientPseudo(@Param("pseudo") String pseudo);
	List<Avis> findByNote(@Param("note") int note);
	List<Avis> findByBouteilleIdBouteille(@Param("idBouteille") Integer idBouteille);
	
	List<Avis> findByDateBetween(
			@Param("deb") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime deb,
			@Param("fin")@DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin);
}
