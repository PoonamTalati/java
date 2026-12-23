package fr.eni.gestionavis.dal;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import fr.eni.gestionavis.bo.Avis;
import fr.eni.gestionavis.bo.Client;
import fr.eni.gestionavis.bo.vin.Bouteille;
import fr.eni.gestionavis.bo.vin.BouteilleId;
import lombok.extern.slf4j.Slf4j;

@SpringBootTest
@Slf4j
public class TestAvisBottleClient {
	@Autowired
	public AvisRepository avisRepository;
	
	@Autowired
	BouteilleRepository bottleRepository;

	@Test
	public void saveAvis()
	{
		BouteilleId bottleid =BouteilleId
				.builder()
				.idBouteille(2298)
				.idRegion(5)
				.idColeur(1)
				.build();
		
		Bouteille bottle = Bouteille
				.builder()
				.id(bottleid)
				.nom("Vin Blanc ENI")
				.build();
		
		Client client= Client.builder().pseudo("bobeponge@email.fr").quantiteCommandee(1).build();
		
		Avis avis= Avis
				.builder()
				.note(4)
				.commentaire("Vin délicieux")
				.date(LocalDateTime.now())
				.build();
		
		avis.setClient(client);
		avis.setBouteille(bottle);
		Avis avisDB= avisRepository.save(avis);
		assertThat(avisDB.getId()).isNotNull();
		assertThat(avisDB.getId()).isNotEmpty();
		
		assertThat(avisDB.getCommentaire()).isNotNull();
		
		final Client clientDb=avisDB.getClient();
		
		assertThat(clientDb).isNotNull();
		assertThat(clientDb.getPseudo()).isEqualTo(client.getPseudo());
		
		final Bouteille bottleDb=avisDB.getBouteille();
		assertThat(bottleDb).isNotNull();
		assertThat(bottleDb.getNom()).isEqualTo(bottle.getNom());
		
		
		
		log.info(avisDB.toString());
		
		
	}
	
	
}