package fr.eni.demo.dal;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import fr.eni.demo.bo.Employe;

@Component
public class EmpolyDAOImpl implements EmployeDAO {

	private List<Employe> empolyees=new ArrayList<Employe>();
	
	@Override
	public void create(Employe employee) {
		empolyees.add(employee);
	}

	@Override
	public Employe read(Integer id) {
		
		return empolyees.stream()
				.filter(item->item.getId()==id)
				.findAny()
				.orElse(null);
	}

	@Override
	public List<Employe> findall() {	
		return empolyees;
	}

	@Override
	public Employe findByImmatriculation(String immatriculation) {
		return empolyees.stream()
				.filter(item->item.getImmatriculation()==immatriculation)
				.findAny()
				.orElse(null);
	}

	@Override
	public void update(Employe employee) {
		Employe emp=read(employee.getId());
		if(emp!=null)
		{
			emp.setEmail(employee.getEmail());
			emp.setNom(employee.getNom());
			emp.setPrenom(emp.getPrenom());
		}
	}

	@Override
	public void delete(Employe employee) {
		empolyees.remove(employee);

	}

}
