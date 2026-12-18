package fr.eni.demo.dal;

import java.util.List;

import fr.eni.demo.bo.Employe;


public interface EmployeDAO {
	
	public void create(Employe employee);
	public Employe read(Integer id);
	public List<Employe> findall();
	public Employe findByImmatriculation(String immatriculation);
	public void update(Employe employee);
	public void delete(Employe employee);
	
}
