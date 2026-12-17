package fr.eni.demo.dal;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.eni.demo.bo.Employer;

public interface  EmployeRepository extends JpaRepository<Employer,Integer>
{

}
