package fr.eni.gestionavis.dal;

import org.springframework.data.mongodb.repository.MongoRepository;

import fr.eni.gestionavis.bo.Avis;

public interface AvisRepository extends MongoRepository<Avis, String>{

}
