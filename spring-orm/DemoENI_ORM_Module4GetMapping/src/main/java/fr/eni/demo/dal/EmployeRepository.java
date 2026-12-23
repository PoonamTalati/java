package fr.eni.demo.dal;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.eni.demo.bo.Employe;



public interface  EmployeRepository extends JpaRepository<Employe,Integer>
{
		
}
