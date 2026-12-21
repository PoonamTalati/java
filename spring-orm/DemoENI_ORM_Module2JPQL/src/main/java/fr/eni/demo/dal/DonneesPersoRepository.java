package fr.eni.demo.dal;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.eni.demo.bo.stagiarie.DonneesPerso;

public interface DonneesPersoRepository extends JpaRepository<DonneesPerso, Integer>{

}
