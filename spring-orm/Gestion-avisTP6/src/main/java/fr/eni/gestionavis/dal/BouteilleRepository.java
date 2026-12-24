package fr.eni.gestionavis.dal;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import fr.eni.gestionavis.bo.vin.Bouteille;
import fr.eni.gestionavis.bo.vin.BouteilleId;

@RepositoryRestResource(collectionResourceRel = "bouteille",path = "bouteille")
public interface BouteilleRepository extends MongoRepository<Bouteille, BouteilleId> {

}
