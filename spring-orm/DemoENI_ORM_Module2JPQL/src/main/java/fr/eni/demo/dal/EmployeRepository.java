package fr.eni.demo.dal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import fr.eni.demo.bo.Employe;
import java.util.List;
import fr.eni.demo.bo.Civilite;



public interface  EmployeRepository extends JpaRepository<Employe,Integer>
{
	@Query("SELECT e FROM Employe e WHERE e.email = :email")
	Employe findByEmailWithJPQL(@Param("email") String email);

	Employe findByImmatriculation(@Param("immatriculation") String immatriculation);
	
	List<Employe> findByOrderByCivilite();

}
