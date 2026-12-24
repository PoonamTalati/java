package fr.eni.cave.dal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import fr.eni.cave.bo.LignePanier;
import fr.eni.cave.bo.Panier;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@DataJpaTest
public class TestOneToManyUni {
	@Autowired
	private TestEntityManager entityManager;

	@Autowired
	PanierRepository repository;

	private List<LignePanier> lignerPanier;
	private Panier panier;
	
	
	  @Test public void test_save_nouvelleLigne_nouveauPanier() { int qte = 4;
	  LignePanier l1= LignePanier .builder() .quantite(qte) .prix(qte*10f)
	  .build();
	  
	  Panier p1= new Panier(); p1.setPrixTotal(l1.getPrix());
	  p1.getLignesPanier().add(l1);
	  
	  final Panier panierDB=repository.save(p1);
	  assertThat(panierDB.getId()).isGreaterThan(0);
	  assertThat(panierDB.getLignesPanier()).isNotNull();
	  assertThat(panierDB.getLignesPanier()).isNotEmpty();
	  assertThat(panierDB.getLignesPanier().size()).isEqualTo(1);
	  log.info(panierDB.toString()); }
	  
	  @Test public void test_save_Panier() { Panier newPanierDb= panierEnDB(); int
	  qte = 4; LignePanier l1= LignePanier .builder() .quantite(qte) .prix(qte*10f)
	  .build();
	  
	  
	  newPanierDb.setPrixTotal(newPanierDb.getPrixTotal()+ l1.getPrix());
	  newPanierDb.getLignesPanier().add(l1);
	  
	  final Panier panierDB=repository.save(newPanierDb);
	  assertThat(panierDB.getId()).isGreaterThan(0);
	  assertThat(panierDB.getLignesPanier()).isNotNull();
	  assertThat(panierDB.getLignesPanier()).isNotEmpty();
	  assertThat(panierDB.getLignesPanier()).hasSize(2);
	  log.info(panierDB.toString()); }
	 
	
	@Test
	public void test_delete_Panier()
	{
		Panier newPanierDb= panierEnDB();
		final List<Integer> listIdLigner = newPanierDb
				.getLignesPanier()
				.stream()
				.map(LignePanier::getId)
				.collect(Collectors.toList());
		
		log.info("Item ids: {}", listIdLigner);
		
		repository.delete(newPanierDb);
		
	
		final Panier panierDB=entityManager.find(Panier.class, newPanierDb.getId());
		entityManager.flush(); entityManager.clear();
		assertNull(panierDB);
		
		assertThat(listIdLigner).isNotNull();
		assertThat(listIdLigner).isNotEmpty();
	
		listIdLigner.forEach(
				id->{
					assertThat(id).isGreaterThan(0);
					LignePanier lpDb=entityManager.find(LignePanier.class, id);
					assertNull(lpDb);
				}
				);
	}
	
	@Test
	public void test_orphane_delete_Panier()
	{
		Panier newPanierDb= panierEnDB();
		final List<Integer> listIdLigner = newPanierDb
				.getLignesPanier()
				.stream()
				.map(LignePanier::getId)
				.collect(Collectors.toList());
		
		newPanierDb.getLignesPanier().clear();
		
		repository.delete(newPanierDb);
		
	
		final Panier panierDB=entityManager.find(Panier.class, newPanierDb.getId());
		entityManager.flush(); entityManager.clear();
		assertNull(panierDB);
		
		assertThat(listIdLigner).isNotNull();
		assertThat(listIdLigner).isNotEmpty();
	
		listIdLigner.forEach(
				id->{
					assertThat(id).isGreaterThan(0);
					LignePanier lpDb=entityManager.find(LignePanier.class, id);
					assertNull(lpDb);
				}
				);
	}
	

	private Panier panierEnDB() {
		final Panier panier = new Panier();
		final LignePanier lp = LignePanier
				.builder()
				.quantite(3)
				.prix(3 * 11.45f)
				.build();
		panier.getLignesPanier().add(lp);
		panier.setPrixTotal(lp.getPrix());

		entityManager.persist(panier);
		entityManager.flush();

		assertThat(panier.getId()).isGreaterThan(0);
		assertThat(lp.getId()).isGreaterThan(0);

		return panier;
	}
}
