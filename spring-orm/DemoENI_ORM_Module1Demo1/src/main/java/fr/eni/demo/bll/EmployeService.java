package fr.eni.demo.bll;

import java.util.List;

import fr.eni.demo.bo.Adresse;
import fr.eni.demo.bo.Employer;

public interface EmployeService {

	public void add(Employer employee);
	public List<Employer> getAll();
	
	public void addEmployee(Employer emp, Adresse address);
}
