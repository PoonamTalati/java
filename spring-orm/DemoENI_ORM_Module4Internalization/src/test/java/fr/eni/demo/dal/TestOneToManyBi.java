package fr.eni.demo.dal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import fr.eni.demo.bo.stagiarie.DonneesPerso;
import fr.eni.demo.bo.stagiarie.EtudiantEni;
import fr.eni.demo.bo.stagiarie.Promo;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@DataJpaTest
public class TestOneToManyBi {
	@Autowired
	private TestEntityManager entityManager;

	@Autowired
	PromoRepository promoRepository;
	
	private List<EtudiantEni> datas;
	private Promo promo;
	
	@BeforeEach
	void jeuDeDonnees() {
		datas = new ArrayList<>();
		String immatriculation = "ENI_CAMPUS_20231187";

		for (int i = 1; i < 4; i++) {
			final DonneesPerso donneesPerso = DonneesPerso
					.builder()
					.nom("Nom" + i)
					.prenom("Prenom" + i)
					.numDom("02XXXXXXXX")
					.numPortable("07XXXXXXXX")
					.emailPersonnel("Nom" + i + ".Prenom" + i + "@perso.fr")
					.build();
			final EtudiantEni etudiant = EtudiantEni
					.builder()
					.immatriculation(immatriculation + i)
					.email("pnom" + i + "@campus-eni.fr")
					.build();
			etudiant.setDonnePerso(donneesPerso);
			donneesPerso.setEtudiantEni(etudiant);
			datas.add(etudiant);
			
			promo = Promo
					.builder()
					.nom("EDWM_TEST")
					.build();

			// Association OneToMany Bidirectionnelle
			promo.setEtudiantList(datas);
			datas.forEach(e -> {
				e.setPromo(promo);
			});
		}
	}

	@Test
	public void test_save() {
		// Appel du comportement
		final Promo promoDB = promoRepository.save(promo);
		// Vérification de l'identifiant
		assertThat(promoDB.getId()).isGreaterThan(0);

		// Vérification de la cascade de l'association
		assertThat(promoDB.getEtudiantList()).isNotNull();
		assertThat(promoDB.getEtudiantList()).isNotEmpty();
		assertThat(promoDB.getEtudiantList().size()).isEqualTo(3);
		log.info(promoDB.toString());
	}

	@Test
	public void test_delete() {
		// Contexte de la DB
		final Promo promoDB = entityManager.persist(promo);
		entityManager.flush();
		assertThat(promoDB.getId()).isGreaterThan(0);
		assertThat(promoDB.getEtudiantList()).isNotNull();
		assertThat(promoDB.getEtudiantList()).isNotEmpty();
		List<EtudiantEni> etudiantsDB = promoDB.getEtudiantList();
		List<String> listeIdEtudiantEniDB = etudiantsDB
				.stream()
				.map(EtudiantEni::getImmatriculation)
				.collect(Collectors.toList());

		// Appel du comportement
		promoRepository.delete(promoDB);

		// Vérification que l'entité a été supprimée
		final Promo promoDB2 = entityManager.find(Promo.class, promo.getId());
		assertNull(promoDB2);
		// Vérifier que tous les EtudiantEni sont supprimés par cascade
		assertThat(listeIdEtudiantEniDB).isNotNull();
		assertThat(listeIdEtudiantEniDB).isNotEmpty();
		listeIdEtudiantEniDB.forEach(etudiantId -> {
			assertThat(etudiantId).isNotNull();
			EtudiantEni etudiantDB = entityManager.find(EtudiantEni.class, etudiantId);
			assertNull(etudiantDB);
		});
	}

	@Test
	public void test_orphanRemoval() {
		// Contexte de la DB
		final Promo promoDB = entityManager.persist(promo);
		entityManager.flush();
		assertThat(promoDB.getId()).isGreaterThan(0);
		assertThat(promoDB.getEtudiantList()).isNotNull();
		assertThat(promoDB.getEtudiantList()).isNotEmpty();
		List<EtudiantEni> etudiantsDB = promoDB.getEtudiantList();
		List<String> listeIdEtudiantEniDB = etudiantsDB
				.stream()
				.map(EtudiantEni::getImmatriculation)
				.collect(Collectors.toList());

		// Détacher les employés de leur promo
		promo.getEtudiantList().clear();

		// Appel du comportement
		promoRepository.delete(promo);

		// Vérification que l'entité a été supprimée
		final Promo promoDB2 = entityManager.find(Promo.class, promo.getId());
		assertNull(promoDB2);

		// Vérifier que tous les EtudiantEni sont supprimés par orphanRemoval
		assertThat(listeIdEtudiantEniDB).isNotNull();
		assertThat(listeIdEtudiantEniDB).isNotEmpty();
		listeIdEtudiantEniDB.forEach(etudiantId -> {
			assertThat(etudiantId).isNotNull();
			EtudiantEni etudiantDB = entityManager.find(EtudiantEni.class, etudiantId);
			assertNull(etudiantDB);
		});
	}

	
}
