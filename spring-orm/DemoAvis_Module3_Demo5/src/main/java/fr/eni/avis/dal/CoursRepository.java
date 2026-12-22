package fr.eni.avis.dal;

import org.springframework.data.mongodb.repository.MongoRepository;

import fr.eni.avis.bo.Cours;
import fr.eni.avis.bo.CoursId;

public interface CoursRepository extends MongoRepository<Cours, CoursId> {

}
