package fr.eni.avis.dal;

import org.springframework.data.mongodb.repository.MongoRepository;

import fr.eni.avis.bo.Formateur;

public interface FormateurRepository extends  MongoRepository<Formateur,String>{

}
