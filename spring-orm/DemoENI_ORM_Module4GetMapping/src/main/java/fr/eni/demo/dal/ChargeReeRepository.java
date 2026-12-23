package fr.eni.demo.dal;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.eni.demo.bo.formation.ChargeRelationsEcoleEntreprises;

public interface ChargeReeRepository extends JpaRepository<ChargeRelationsEcoleEntreprises, Integer>{

}
