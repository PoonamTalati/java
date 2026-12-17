package fr.eni.demo.associations;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import fr.eni.demo.bo.Adresse;
import fr.eni.demo.bo.Employer;
import fr.eni.demo.dal.EmployeRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@DataJpaTest
public class TestOneToOneUni {
    @Autowired
    EmployeRepository repository;

    @Autowired
    TestEntityManager entityManager;

    Adresse adresse;
    Employer employe;

    @BeforeEach
    public void before() {
	adresse = Adresse.builder()
			 .rue("15 rue de Paris")
			 .codePostal("35000")
			 .ville("Rennes")
			 .build();

	employe = Employer.builder()
			 .nom("BAILLE")
			 .prenom("Anne-Lise")
			 .email("abaille@campus-eni.fr")
			 .immatriculation("ENI_ECOLE_12398")
			 .numDom("02XXXXXXXX")
			 .build();

	// Association
	employe.setAddress(adresse);
    }
}
