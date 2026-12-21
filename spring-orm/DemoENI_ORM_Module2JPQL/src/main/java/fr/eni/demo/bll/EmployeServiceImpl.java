package fr.eni.demo.bll;
import java.util.List;

import org.springframework.stereotype.Service;

import fr.eni.demo.bo.Adresse;
import fr.eni.demo.bo.Employe;
import fr.eni.demo.dal.AddressRepository;
import fr.eni.demo.dal.EmployeRepository;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class EmployeServiceImpl implements EmployeService {

    private final AddressRepository addressRepository;
    private final EmployeRepository employeRepository;

    public EmployeServiceImpl(EmployeRepository employeRepository, AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
        this.employeRepository = employeRepository;
    }

    @Override
    public void add(Employe employee) {
        validateEmployee(employee);
        employeRepository.save(employee);
    }

    @Override
   
    public List<Employe> getAll() {
        return employeRepository.findAll();
    }

    @Override
    public void addEmployee(Employe emp, Adresse address) {
        validateEmployee(emp);
        if (address == null) {
            throw new IllegalArgumentException("Class Address is null");
        }
        // Wire the association here if Employe <-> Adresse is mapped
        employeRepository.save(emp);
        addressRepository.save(address);
    }

    private void validateEmployee(Employe employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Class Employee is null");
        }
        validImmatriculation(employee);
        validStringNotNull(employee.getNom(), "Lastname can not be null");
        validStringNotNull(employee.getPrenom(), "Firstname can not be null");
    }

    private void validStringNotNull(String data, String errMessage) {
        if (data == null || data.isBlank()) {
            throw new IllegalArgumentException(errMessage);
        }
    }

    private void validImmatriculation(Employe employee) {
        validStringNotNull(employee.getImmatriculation(), "L'immatriculation n'a pas été renseignée");
        if (employeRepository.findByImmatriculation(employee.getImmatriculation()) != null) {
            throw new IllegalStateException("L'immatriculation doit être unique");
        }
    }
}