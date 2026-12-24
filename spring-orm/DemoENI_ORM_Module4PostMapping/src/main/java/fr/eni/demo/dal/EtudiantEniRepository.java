package fr.eni.demo.dal;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.eni.demo.bo.stagiarie.EtudiantEni;

public interface EtudiantEniRepository extends JpaRepository<EtudiantEni, String>{

}
