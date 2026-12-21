package fr.eni.cave.dal;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import fr.eni.cave.bo.Bouteille;
import fr.eni.cave.bo.Couleur;
import fr.eni.cave.bo.Region;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@DataJpaTest
public class TestManyToOne {
	@Autowired
	private TestEntityManager entityManager;

	@Autowired
	BouteilleRepository bouteilleRepository;

	@Autowired
	CouleurRepository couleurRepository;
	
	@Autowired
	RegionRepository regionRepository;
	
	Couleur rouge;
	Couleur blanc;
	Couleur rose;
	
	Region grandEst;
	Region paysDeLaLoire;
	Region nouvelleAquitaine;

	@BeforeEach
	public void initDB() {
		rouge = Couleur
				.builder()
				.nom("Rouge")
				.build();
		
		blanc = Couleur
				.builder()
				.nom("Blanc")
				.build();
				
		rose = Couleur
				.builder()
				.nom("Rosé")
				.build();
				
		couleurRepository.save(rouge);
		couleurRepository.save(blanc);
		couleurRepository.save(rose);
				
		grandEst = 
				Region
				.builder()
				.nom("Grand Est")
				.build();
		
		paysDeLaLoire = 
				Region
				.builder()
				.nom("Pays de la Loire")
				.build();
		
		nouvelleAquitaine = 
				Region
				.builder()
				.nom("Nouvelle Aquitaine")
				.build();
		
		regionRepository.save(grandEst);
		regionRepository.save(paysDeLaLoire);
		regionRepository.save(nouvelleAquitaine);
	}

	//TODO

	private List<Bouteille> jeuDeDonnees() {
		List<Bouteille> bouteilles = new ArrayList<>();
		bouteilles.add(Bouteille
				.builder()
				.nom("Blanc du DOMAINE ENI Ecole")
				.millesime("2022")
				.prix(23.95f)
				.quantite(1298)
				.region(paysDeLaLoire)
				.couleur(blanc)
				.build());
		bouteilles.add(Bouteille
				.builder()
				.nom("Rouge du DOMAINE ENI Ecole")
				.millesime("2018")
				.prix(11.45f)
				.quantite(987)
				.region(paysDeLaLoire)
				.couleur(rouge)
				.build());
		bouteilles.add(Bouteille
				.builder()
				.nom("Blanc du DOMAINE ENI Service")
				.millesime("2022")
				.prix(34)
				.petillant(true)
				.quantite(111)
				.region(grandEst)
				.couleur(blanc)
				.build());
		bouteilles.add(Bouteille
				.builder()
				.nom("Rouge du DOMAINE ENI Service")
				.millesime("2012")
				.prix(8.15f)
				.quantite(344)
				.region(paysDeLaLoire)
				.couleur(rouge)
				.build());
		bouteilles.add(Bouteille
				.builder()
				.nom("Rosé du DOMAINE ENI")
				.millesime("2020")
				.prix(33)
				.quantite(1987)
				.region(nouvelleAquitaine)
				.couleur(rose)
				.build());
		return bouteilles;
	}
	
	
	@Test
	public void testsave()
	{
		List<Bouteille> bouteillesList=jeuDeDonnees();
		bouteillesList.forEach(bottle->{
			entityManager.persist(bottle);
			assertThat(bottle).isNotNull();
			assertThat(bottle.getId()).isGreaterThan(0);
		});
		List<Bouteille> bouteillesListDB=bouteilleRepository.findAll();
		bouteillesListDB.forEach(bottle->{
			assertThat(bottle.getId()).isGreaterThan(0);
			assertThat(bottle.getCouleur().getId()).isGreaterThan(0);
			assertThat(bottle.getRegion().getId()).isGreaterThan(0);
		});
	}
	@Test
	public void testsaveOneBottle()
	{
		Bouteille bottle=Bouteille
				.builder()
				.nom("Blanc du DOMAINE ENI Ecole")
				.millesime("2022")
				.prix(23.95f)
				.quantite(1298)
				.region(paysDeLaLoire)
				.couleur(blanc)
				.build();
		
		entityManager.persist(bottle);
		assertThat(bottle).isNotNull();
		assertThat(bottle.getId()).isGreaterThan(0);
			assertThat(bottle.getId()).isGreaterThan(0);
			assertThat(bottle.getCouleur().getId()).isGreaterThan(0);
			assertThat(bottle.getRegion().getId()).isGreaterThan(0);
		
	}
	@Test
	public void testdeleteBottle()
	{
		Bouteille bottle=Bouteille
				.builder()
				.nom("Blanc du DOMAINE ENI Ecole")
				.millesime("2022")
				.prix(23.95f)
				.quantite(1298)
				.region(paysDeLaLoire)
				.couleur(blanc)
				.build();
		
		entityManager.persistAndFlush(bottle);
		
		Integer bottleId=bottle.getId();
		Integer colorid=bottle.getCouleur().getId();
		Integer region=bottle.getRegion().getId();
		
		assertThat(bottleId).isGreaterThan(0);
		assertThat(colorid).isGreaterThan(0);
		assertThat(region).isGreaterThan(0);
		
		entityManager.remove(bottle);
		entityManager.flush();
		
		assertThat(bouteilleRepository.findById(bottleId)).isEmpty();
		assertThat(couleurRepository.findById(colorid)).isNotEmpty();
		assertThat(regionRepository.findById(region)).isNotEmpty();
		
		final List<Region> regions = regionRepository.findAll();
		assertThat(regions).isNotNull();
		assertThat(regions).isNotEmpty();
		assertThat(regions).hasSize(3);
		final List<Couleur> couleurs = couleurRepository.findAll();
		assertThat(couleurs).isNotNull();
		assertThat(couleurs).isNotEmpty();
		assertThat(couleurs.size()).isEqualTo(3);
		
		
	}
}
