package fr.eni.demo.bll;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import fr.eni.demo.bo.Employer;
import fr.eni.demo.dal.AddressRepository;
import fr.eni.demo.dal.EmployeDAO;
import fr.eni.demo.dal.EmployeRepository;
import lombok.extern.slf4j.Slf4j;

@SpringBootTest
@Slf4j
public class TestEmployeService {
	private EmployeService employeeService;
	
	@Mock
	private EmployeRepository employeDaoRepository;
	
	@Mock
	private AddressRepository addressRepository;
	
	@BeforeEach
	void init()
	{
		MockitoAnnotations.openMocks(this);
		employeeService=new EmployeServiceImpl(employeDaoRepository,addressRepository);
	}
	
	@Test
	void test_add_withAllParameter()
	{
		int id=1;
		Employer annelise= Employer.builder()
				.id(id)
				.nom("Baille")
				.prenom("Anne-Lise")
				.immatriculation("FR-156265")
				.numDom("0752431124")
				.numPortable("56894512")
				.build();
		
		when(employeDaoRepository.findById(id)).thenReturn(Optional.of(annelise));
		 
		employeeService.add(annelise);
		
		Optional<Employer> op=employeDaoRepository.findById(id);
		Employer emp= op.get();
		assertNotNull(emp);
		assertThat(annelise.getImmatriculation()).isEqualTo(emp.getImmatriculation());
		assertThat(annelise.getEmail()).isEqualTo(emp.getEmail());
		assertThat(annelise.getNom()).isEqualTo(emp.getNom());
		assertThat(annelise.getPrenom()).isEqualTo(emp.getPrenom());
		assertThat(annelise.getImmatriculation()).isEqualTo(emp.getImmatriculation());
		
	}
	
	@Test
	public void testNullEmployee()
	{
		assertThrows(RuntimeException.class, ()->employeeService.add(null));
	}
	@Test
	public void testImmatriculEmployee()
	{
	
		Employer emp1= Employer.builder()
				.id(1)
				.nom("Baille")
				.prenom("Anne-Lise")
				.immatriculation("FR-156265")
				.numDom("0752431124")
				.numPortable("56894512")
				.build();
		
		employeeService.add(emp1);
		//Todo task to be done
		//when(employeDaoRepository.f++++++++indByImmatriculation("FR-156265")).thenReturn(emp1);
		
		Employer emp2= Employer.builder()
				.id(2)
				.nom("Talati")
				.prenom("Poonam")
				.immatriculation("FR-156265")
				.numDom("06894523")
				.numPortable("123456789")
				.build();
		
		//assertThrows(RuntimeException.class, ()->employeeService.add(emp2));
	}
}
