package fr.eni.gestionavis.dal;

import org.springframework.data.mongodb.repository.MongoRepository;

import fr.eni.gestionavis.bo.Client;

public interface ClientRepository extends MongoRepository<Client, String>{

}
