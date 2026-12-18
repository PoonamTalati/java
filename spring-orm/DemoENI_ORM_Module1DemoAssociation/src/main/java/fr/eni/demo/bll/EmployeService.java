package fr.eni.demo.bll;

import java.util.List;

import fr.eni.demo.bo.Adresse;
import fr.eni.demo.bo.Employe;


public interface EmployeService {

	public void add(Employe employee);
	public List<Employe> getAll();
	
	public void addEmployee(Employe emp, Adresse address);
}
