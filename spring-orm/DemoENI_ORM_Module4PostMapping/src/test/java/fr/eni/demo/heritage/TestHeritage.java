package fr.eni.demo.heritage;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import fr.eni.demo.dal.EmployeRepository;
import fr.eni.demo.dal.FormateurRepository;

import fr.eni.demo.bo.*;
import fr.eni.demo.bo.formation.ChargeRelationsEcoleEntreprises;
import fr.eni.demo.bo.formation.Formateur;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class TestHeritage {
	@Autowired
	private TestEntityManager entityManager;

	@Autowired
	EmployeRepository employeRepository;

	@Autowired
	FormateurRepository formateurRepository;

	@BeforeEach
	public void jeuDeDonnees() {
		List<Employe> employes = new ArrayList<>();
		employes.add(Employe
				.builder()
				.nom("NICOLAS")
				.prenom("Cédric")
				.email("cnicolas@campus-eni.fr")
				.immatriculation("ENI_ECOLE_10100")
				.numDom("02XXXXXXXX")
				.numPortable("06XXXXXXXX")
				.address(Adresse.builder()
					.rue("chemin de travers")
					.ville("Paris")
					.codePostal("75001")
					.build())
				.build());

		employes.add(Formateur
				.builder()
				.nom("BAILLE")
				.prenom("Anne-Lise")
				.email("abaille@campus-eni.fr")
				.immatriculation("ENI_ECOLE_12398")
				.numDom("02XXXXXXXX")
				.filiere("Développement")
				.address(Adresse.builder()
					.rue("1 rue de Paris")
					.ville("Rennes")
					.codePostal("35000")
					.build())
				.build());

		employes.add(ChargeRelationsEcoleEntreprises
				.builder()
				.nom("PAGEOT")
				.prenom("Emma")
				.email("epageot@campus-eni.fr")
				.immatriculation("ENI_ECOLE_13398")
				.numDom("02XXXXXXXX")
				.numPortable("06XXXXXXXX")
				.numeroBureau("04XXXXXXXX")
				.address(Adresse.builder()
					.rue("1 rue du chemin")
					.ville("Rennes")
					.codePostal("35000")
					.build())
				.build());

		// Contexte de la DB
		employes.forEach(e -> {
			entityManager.persist(e);
			// Vérification de l'identifiant
			assertThat(e.getId()).isGreaterThan(0);
		});
	}


	@Test
	public void test_findAll_Employe() {
		final List<Employe> employes = employeRepository.findAll();

		// Vérification
		assertThat(employes).isNotNull();
		assertThat(employes).isNotEmpty();
		assertThat(employes.size()).isEqualTo(3);
		log.info(employes.toString());
	}
	
	@Test
	public void test_findAll_Formateur() {
		final List<Formateur> formateurs = formateurRepository.findAll();

		// Vérification
		assertThat(formateurs).isNotNull();
		assertThat(formateurs).isNotEmpty();
		assertThat(formateurs.size()).isEqualTo(1);
		log.info(formateurs.toString());
	}

}
