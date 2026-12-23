package fr.eni.gestionavis.dal;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import fr.eni.gestionavis.bo.Avis;
import fr.eni.gestionavis.bo.Client;
import lombok.extern.slf4j.Slf4j;

@SpringBootTest
@Slf4j
public class TestClientAvis {
	@Autowired
	public AvisRepository avisRepository;

	@Test
	public void saveAvis()
	{
		Client client= Client.builder().pseudo("bobeponge@email.fr").quantiteCommandee(1).build();
		
		Avis avis= Avis
				.builder()
				.note(4)
				.commentaire("Vin délicieux")
				.date(LocalDateTime.now())
				.build();
		
		avis.setClient(client);
		Avis avisDB= avisRepository.save(avis);
		assertThat(avisDB.getId()).isNotNull();
		assertThat(avisDB.getId()).isNotEmpty();
		
		assertThat(avisDB.getCommentaire()).isNotNull();
		
		final Client clientDb=avisDB.getClient();
		assertThat(clientDb).isNotNull();
		assertThat(clientDb.getPseudo()).isEqualTo(client.getPseudo());
		log.info(avisDB.toString());
	}
	
	
}