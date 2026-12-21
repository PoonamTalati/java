package fr.eni.demo.dal;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.eni.demo.bo.Etudiant2;
import fr.eni.demo.bo.EtudiantPK2;


public interface EtudiantRepository2 extends JpaRepository<Etudiant2, EtudiantPK2>{

}
