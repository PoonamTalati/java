package fr.eni.gestionavis.dal;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import fr.eni.gestionavis.bo.vin.Bouteille;
import fr.eni.gestionavis.bo.vin.BouteilleId;
import lombok.extern.slf4j.Slf4j;

@SpringBootTest
@Slf4j
public class TestBottle {

	@Autowired
	BouteilleRepository bottleRepository;
	@Test
	void test_save_bootle() {
		BouteilleId bottleid =BouteilleId
				.builder()
				.idBouteille(2298)
				.idRegion(5)
				.idColeur(1)
				.build();
		
		Bouteille cours = Bouteille
				.builder()
				.id(bottleid)
				.nom("Vin Blanc ENI")
				.build();
		bottleRepository.save(cours);
		

		//Vérification en base
		Optional<Bouteille> opt = bottleRepository.findById(bottleid);
		assertThat(opt).isNotNull();
		assertThat(opt.isPresent()).isTrue();
		
		Bouteille bottleDB = opt.get();
		assertThat(bottleDB).isNotNull();
		assertThat(bottleDB.getNom()).isNotNull();
		
		
		log.info(bottleDB.toString());
	}
	
}
