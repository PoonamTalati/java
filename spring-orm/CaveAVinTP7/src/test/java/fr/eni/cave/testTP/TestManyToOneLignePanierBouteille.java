package fr.eni.cave.testTP;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import fr.eni.cave.bo.Bouteille;
import fr.eni.cave.bo.Couleur;
import fr.eni.cave.bo.LignePanier;
import fr.eni.cave.bo.Region;
import fr.eni.cave.dal.LignerPanierRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class TestManyToOneLignePanierBouteille {
	@Autowired
	private TestEntityManager entityManager;

	@Autowired
	LignerPanierRepository repository;
	

	private Bouteille b1;

	@BeforeEach
	public void initDB() {
		final Couleur blanc = Couleur
				.builder()
				.nom("Blanc")
				.build();

		entityManager.persist(blanc);

		final Region paysDeLaLoire = Region
				.builder()
				.nom("Pays de la Loire")
				.build();

		entityManager.persist(paysDeLaLoire);
		entityManager.flush();

		b1 = Bouteille
				.builder()
				.nom("DOMAINE ENI Ecole")
				.millesime("2022")
				.prix(23.95f)
				.quantite(1298)
				.region(paysDeLaLoire)
				.couleur(blanc)
				.build();
		entityManager.persist(b1);
		entityManager.flush();
	}

	@Test
	public void testSave()
	{
		int qte=4;
		LignePanier l1= LignePanier.builder()
				.prix(qte*b1.getPrix())
				.quantite(qte)
				.build();
		
		l1.setBouteille(b1);
		LignePanier LigneDb=repository.save(l1);
		assertThat(LigneDb.getId()).isGreaterThan(0);
		assertThat(LigneDb.getBouteille()).isNotNull();
		assertThat(LigneDb.getPrix()).isEqualTo(qte * b1.getPrix());
		assertThat(LigneDb.getBouteille().getId()).isGreaterThan(0);
		log.info(LigneDb.toString());
	}
//	@Test
//	public void testdelete()
//	{
//		int qte=4;
//		LignePanier l1= LignePanier.builder()
//				.prix(qte*b1.getPrix())
//				.quantite(qte)
//				.build();
//		
//		l1.setBouteille(b1);
//		LignePanier LigneDb=entityManager.persist(l1);
//		entityManager.flush();
//		assertThat(LigneDb.getId()).isGreaterThan(0);
//		
//		
//	
//		repository.delete(LigneDb);
//		
//		LignePanier lignePanier=entityManager.find(LignePanier.class, l1.getId());
//		assertNull(lignePanier);
//		
//		Bouteille bottle=entityManager.find(Bouteille.class, b1.getId());
//		assertNotNull(bottle);
//	}
}
