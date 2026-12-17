package fr.eni.demo.associations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import fr.eni.demo.bo.stagiarie.DonneesPerso;
import fr.eni.demo.bo.stagiarie.EtudiantEni;
import fr.eni.demo.dal.DonneesPersoRepository;
import fr.eni.demo.dal.EtudiantEniRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@DataJpaTest
public class TestOneToOneBi {
	@Autowired
	private TestEntityManager entityManager;

	@Autowired
	EtudiantEniRepository etudiantEniRepository;

	@Autowired
	DonneesPersoRepository donneesPersoRepository;

	@Test
	public void test_save() {
		final String immatriculation = "ENI_CAMPUS_202311872";

		final DonneesPerso donneesPerso = DonneesPerso	.builder()
														.nom("SOPRANO")
														.prenom("Camille")
														.numDom("02XXXXXXXX")
														.numPortable("07XXXXXXXX")
														.emailPersonnel("camille.soprano@perso.fr")
														.build();

		final EtudiantEni etudiant = EtudiantEni.builder()
												.immatriculation(immatriculation)
												.email("csoprano@campus-eni.fr")
												.build();

		// Association bidirectionnelle - il faut associer des 2 côtés
		etudiant.setDonnePerso(donneesPerso);
		donneesPerso.setEtudiantEni(etudiant);

		// Appel du comportement
		final EtudiantEni etudiantDB = etudiantEniRepository.save(etudiant);
		// log.info(etudiant.toString());
		log.info(etudiantDB.toString());

		// Vérification de l'identifiant
		assertThat(etudiantDB.getImmatriculation()).isEqualTo(immatriculation);

		// Vérification de la cascade de l'association
		assertThat(etudiantDB	.getDonnePerso()
								.getId()).isGreaterThan(0);
	}
	@Test
	public void test_save_donneesPerso() {
		final String immatriculation = "ENI_CAMPUS_202311872";

		

		final EtudiantEni etudiant = EtudiantEni.builder()
												.immatriculation(immatriculation)
												.email("csoprano@campus-eni.fr")
												.build();
		
		final DonneesPerso donneesPerso = DonneesPerso	.builder()
				.nom("SOPRANO")
				.prenom("Camille")
				.numDom("02XXXXXXXX")
				.numPortable("07XXXXXXXX")
				.emailPersonnel("camille.soprano@perso.fr")
				.build();

		// Association bidirectionnelle - il faut associer des 2 côtés
		etudiant.setDonnePerso(donneesPerso);
		donneesPerso.setEtudiantEni(etudiant);

		// Appel du comportement
		final EtudiantEni etudiantDB = etudiantEniRepository.save(etudiant);
		// log.info(etudiant.toString());
		log.info(etudiantDB.toString());

		// Vérification de l'identifiant
		assertThat(etudiantDB.getImmatriculation()).isEqualTo(immatriculation);

		// Vérification de la cascade de l'association
		assertThat(etudiantDB	.getDonnePerso()
								.getId()).isGreaterThan(0);
	}
	@Test
	public void test_save_deleteStudent() {
		final String immatriculation = "ENI_CAMPUS_202311872";

		

		final EtudiantEni etudiant = EtudiantEni.builder()
												.immatriculation(immatriculation)
												.email("csoprano@campus-eni.fr")
												.build();
		
		final DonneesPerso donneesPerso = DonneesPerso	.builder()
				.nom("SOPRANO")
				.prenom("Camille")
				.numDom("02XXXXXXXX")
				.numPortable("07XXXXXXXX")
				.emailPersonnel("camille.soprano@perso.fr")
				.build();

		// Association bidirectionnelle - il faut associer des 2 côtés
		etudiant.setDonnePerso(donneesPerso);
		donneesPerso.setEtudiantEni(etudiant);

		entityManager.persist(etudiant);
		entityManager.flush();
		
		// Appel du comportement
		etudiantEniRepository.delete(etudiant);
		// log.info(etudiant.toString());
		DonneesPerso donneDb=entityManager.find(DonneesPerso.class, donneesPerso.getId());
		assertNull(donneDb);
		EtudiantEni etuDb=entityManager.find(EtudiantEni.class, etudiant.getImmatriculation());
		assertNull(etuDb);

		
	}
	@Test
	public void test_save_deletedonneesPerso() {
		final String immatriculation = "ENI_CAMPUS_202311872";

		

		final EtudiantEni etudiant = EtudiantEni.builder()
												.immatriculation(immatriculation)
												.email("csoprano@campus-eni.fr")
												.build();
		
		final DonneesPerso donneesPerso = DonneesPerso	.builder()
				.nom("SOPRANO")
				.prenom("Camille")
				.numDom("02XXXXXXXX")
				.numPortable("07XXXXXXXX")
				.emailPersonnel("camille.soprano@perso.fr")
				.build();

		// Association bidirectionnelle - il faut associer des 2 côtés
		etudiant.setDonnePerso(donneesPerso);
		donneesPerso.setEtudiantEni(etudiant);

		entityManager.persist(etudiant);
		entityManager.flush();
		
		// Appel du comportement
		donneesPersoRepository.delete(donneesPerso);
		// log.info(etudiant.toString());
		DonneesPerso donneDb=entityManager.find(DonneesPerso.class, donneesPerso.getId());
		assertNull(donneDb);
		EtudiantEni etuDb=entityManager.find(EtudiantEni.class, etudiant.getImmatriculation());
		assertNull(etuDb);

		
	}
	@Test
	public void test_save_deleteStudentOrphanse() {
		final String immatriculation = "ENI_CAMPUS_202311872";

		

		final EtudiantEni etudiant = EtudiantEni.builder()
												.immatriculation(immatriculation)
												.email("csoprano@campus-eni.fr")
												.build();
		
		final DonneesPerso donneesPerso = DonneesPerso	.builder()
				.nom("SOPRANO")
				.prenom("Camille")
				.numDom("02XXXXXXXX")
				.numPortable("07XXXXXXXX")
				.emailPersonnel("camille.soprano@perso.fr")
				.build();

		// Association bidirectionnelle - il faut associer des 2 côtés
		etudiant.setDonnePerso(donneesPerso);
		donneesPerso.setEtudiantEni(etudiant);

		entityManager.persist(etudiant);
		entityManager.flush();
		etudiant.setDonnePerso(null);
		// Appel du comportement
		etudiantEniRepository.delete(etudiant);
		// log.info(etudiant.toString());
		DonneesPerso donneDb=entityManager.find(DonneesPerso.class, donneesPerso.getId());
		assertNull(donneDb);
		EtudiantEni etuDb=entityManager.find(EtudiantEni.class, etudiant.getImmatriculation());
		assertNull(etuDb);

		
	}

}
