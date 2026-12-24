package fr.eni.avis.dal;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import fr.eni.avis.bo.Formateur;

@RepositoryRestResource(collectionResourceRel = "formateur", path = "formateur")
public interface FormateurRepository extends  MongoRepository<Formateur,String>{

}
