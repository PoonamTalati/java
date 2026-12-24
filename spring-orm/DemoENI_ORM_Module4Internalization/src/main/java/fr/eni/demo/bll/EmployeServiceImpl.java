package fr.eni.demo.bll;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.eni.demo.bo.Adresse;
import fr.eni.demo.bo.Employe;
import fr.eni.demo.dal.AddressRepository;
import fr.eni.demo.dal.EmployeRepository;
import jakarta.transaction.Transactional;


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
	public void add(Employe employee) {
		
		if(employee==null)
		{
			throw new RuntimeException("Class Employee is null");
		}
		validimmatriculation(employee);
		validStringNotNull(employee.getNom(), "Lastname can not be null");
		validStringNotNull(employee.getPrenom(), "Firstname can not be null");
		
		
		employeRepository.save(employee);
	}

	@Override
	public List<Employe> getAll() {
		return employeRepository.findAll();
	}

	private void validStringNotNull(String data, String errMessage) {
		if (data == null || data.isBlank()) {
			throw new RuntimeException(errMessage);
		}
	}
	private void validimmatriculation(Employe emp) {
		
		validStringNotNull(emp.getImmatriculation(), "Registartion number can not be empty.");
	
		Employe empdb=employeRepository.findByImmatriculation(emp.getImmatriculation());
		if(empdb!=null)
		{
			throw new RuntimeException("The immatriculation can not be duplicate");
		}
	}

	@Override
	@Transactional
	public void addEmployee(Employe emp, Adresse address) throws Exception {
		if(emp==null)
		{
			throw new RuntimeException("Class Employee is null");
		}
		validimmatriculation(emp);
		validStringNotNull(emp.getNom(), "Lastname can not be null");
		validStringNotNull(emp.getPrenom(), "Firstname can not be null");
		if (employeRepository.existsByEmail(emp.getEmail())) {
		    throw new Exception("Email already in use: " + emp.getEmail());
		}
		try
		{
			employeRepository.save(emp);
		}
		catch (Exception e) {
			throw new RuntimeException("Employee Data can not be saved. ");
		}
		
		
		if(address==null)
		{
			throw new RuntimeException("Class Address is null");
		}
		
		
			addressRepository.save(address);
	
	}
	
	@Override
	public Employe chargerUnEmployeParId(int id) {
		// Validation de l'identifiant
		if (id <= 0) {
			throw new RuntimeException("Identifiant n'existe pas");
		}

		final Optional<Employe> opt = employeRepository.findById(id);
		if (opt.isPresent()) {
			return opt.get();
		}
		// Identifiant correspond à aucun enregistrement en base
		throw new RuntimeException("Aucun employé correspond");
	}



}
