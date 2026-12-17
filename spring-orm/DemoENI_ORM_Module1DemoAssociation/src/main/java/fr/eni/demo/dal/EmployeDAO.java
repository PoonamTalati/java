package fr.eni.demo.dal;

import java.util.List;

import fr.eni.demo.bo.Employer;

public interface EmployeDAO {
	
	public void create(Employer employee);
	public Employer read(Integer id);
	public List<Employer> findall();
	public Employer findByImmatriculation(String immatriculation);
	public void update(Employer employee);
	public void delete(Employer employee);
	
}
