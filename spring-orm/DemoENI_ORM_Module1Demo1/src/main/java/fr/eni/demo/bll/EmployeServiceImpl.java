package fr.eni.demo.bll;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

import fr.eni.demo.bo.Employer;
import fr.eni.demo.dal.EmployeDAO;
import fr.eni.demo.dal.EmpolyDAOImpl;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service

public class EmployeServiceImpl implements EmployeService {

	EmployeDAO employeeService;
	
	@Override
	public void add(Employer employee) {
		
		if(employee==null)
		{
			throw new RuntimeException("Class Employee is null");
		}
		validimmatriculation(employee.getImmatriculation());
		validStringNotNull(employee.getNom(), "Lastname can not be null");
		validStringNotNull(employee.getPrenom(), "Firstname can not be null");
		
		
		employeeService.create(employee);
	}

	@Override
	public List<Employer> getAll() {
		return employeeService.findall();
	}

	private void validStringNotNull(String data, String errMessage) {
		if (data == null || data.isBlank()) {
			throw new RuntimeException(errMessage);
		}
	}
	private void validimmatriculation(String immatriculation) {
		Employer emp= employeeService.findByImmatriculation(immatriculation);
		if(emp!=null)
		{
			throw new RuntimeException("The immatriculation can not be duplicate");
		}
	}

}
