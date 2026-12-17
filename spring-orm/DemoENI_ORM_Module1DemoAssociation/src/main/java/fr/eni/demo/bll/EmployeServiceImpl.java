package fr.eni.demo.bll;

import fr.eni.demo.dal.AddressRepository;
import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

import fr.eni.demo.bo.Adresse;
import fr.eni.demo.bo.Employer;
import fr.eni.demo.dal.EmployeDAO;
import fr.eni.demo.dal.EmployeRepository;
import fr.eni.demo.dal.EmpolyDAOImpl;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;


@Service

public class EmployeServiceImpl implements EmployeService {

	private final AddressRepository addressRepository;
	private final EmployeRepository employeRepository; 
	//EmployeDAO employeeService;

	EmployeServiceImpl(EmployeRepository employeRepository,AddressRepository addressRepository) {
		this.addressRepository = addressRepository;
		this.employeRepository=employeRepository;
	}
	
	@Override
	public void add(Employer employee) {
		
		if(employee==null)
		{
			throw new RuntimeException("Class Employee is null");
		}
		validimmatriculation(employee.getImmatriculation());
		validStringNotNull(employee.getNom(), "Lastname can not be null");
		validStringNotNull(employee.getPrenom(), "Firstname can not be null");
		
		
		employeRepository.save(employee);
	}

	@Override
	public List<Employer> getAll() {
		return employeRepository.findAll();
	}

	private void validStringNotNull(String data, String errMessage) {
		if (data == null || data.isBlank()) {
			throw new RuntimeException(errMessage);
		}
	}
	private void validimmatriculation(String immatriculation) {
		//Employer emp= employeeService.findByImmatriculation(immatriculation);
		//TO DO Need to implement this after
		Employer emp=null;
		if(emp!=null)
		{
			throw new RuntimeException("The immatriculation can not be duplicate");
		}
	}

	@Override
	@Transactional
	public void addEmployee(Employer emp, Adresse address) {
		if(emp==null)
		{
			throw new RuntimeException("Class Employee is null");
		}
		validimmatriculation(emp.getImmatriculation());
		validStringNotNull(emp.getNom(), "Lastname can not be null");
		validStringNotNull(emp.getPrenom(), "Firstname can not be null");
		
		employeRepository.save(emp);
		
		if(address==null)
		{
			throw new RuntimeException("Class Address is null");
		}
		
		addressRepository.save(address);
	}

}
