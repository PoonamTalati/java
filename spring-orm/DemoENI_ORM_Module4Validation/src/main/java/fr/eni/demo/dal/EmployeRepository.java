package fr.eni.demo.dal;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.eni.demo.bo.Employe;
import java.util.List;




public interface  EmployeRepository extends JpaRepository<Employe,Integer>
{
	Employe findByImmatriculation(String immatriculation);
	boolean existsByEmail(String email);
}
