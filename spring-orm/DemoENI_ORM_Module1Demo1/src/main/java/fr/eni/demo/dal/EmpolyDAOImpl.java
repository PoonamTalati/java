package fr.eni.demo.dal;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import fr.eni.demo.bo.Employer;

@Component
public class EmpolyDAOImpl implements EmployeDAO {

	private List<Employer> empolyees=new ArrayList<Employer>();
	
	@Override
	public void create(Employer employee) {
		empolyees.add(employee);
	}

	@Override
	public Employer read(Integer id) {
		
		return empolyees.stream()
				.filter(item->item.getId()==id)
				.findAny()
				.orElse(null);
	}

	@Override
	public List<Employer> findall() {	
		return empolyees;
	}

	@Override
	public Employer findByImmatriculation(String immatriculation) {
		return empolyees.stream()
				.filter(item->item.getImmatriculation()==immatriculation)
				.findAny()
				.orElse(null);
	}

	@Override
	public void update(Employer employee) {
		Employer emp=read(employee.getId());
		if(emp!=null)
		{
			emp.setEmail(employee.getEmail());
			emp.setNom(employee.getNom());
			emp.setPrenom(emp.getPrenom());
		}
	}

	@Override
	public void delete(Employer employee) {
		empolyees.remove(employee);

	}

}
