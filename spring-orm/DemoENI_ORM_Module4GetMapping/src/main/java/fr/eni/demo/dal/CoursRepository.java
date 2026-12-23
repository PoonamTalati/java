package fr.eni.demo.dal;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.eni.demo.bo.formation.Cours;
import fr.eni.demo.bo.formation.Formateur;

public interface CoursRepository extends JpaRepository<Cours, Integer>{

}
