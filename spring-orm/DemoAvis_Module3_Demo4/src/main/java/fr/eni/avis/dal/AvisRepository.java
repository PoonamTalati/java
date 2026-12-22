package fr.eni.avis.dal;

import org.springframework.data.mongodb.repository.MongoRepository;

import fr.eni.avis.bo.Avis;

public interface AvisRepository extends MongoRepository<Avis, String> {

}
