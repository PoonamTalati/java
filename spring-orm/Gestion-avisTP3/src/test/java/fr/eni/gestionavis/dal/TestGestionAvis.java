package fr.eni.gestionavis.dal;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import fr.eni.gestionavis.bo.Avis;
import lombok.extern.slf4j.Slf4j;

@SpringBootTest
@Slf4j
public class TestGestionAvis {
	
	@Autowired
	public AvisRepository avisRepository;

	@Test
	public void saveAvis()
	{
		Avis avis= Avis
				.builder()
				.note(4)
				.commentaire("Vin délicieux")
				.date(LocalDateTime.now())
				.build();
		Avis avisDB= avisRepository.save(avis);
		assertThat(avisDB.getId()).isNotNull();
		assertThat(avisDB.getId()).isNotEmpty();
		
		assertThat(avisDB.getCommentaire()).isNotNull();
		log.info(avisDB.toString());
	}
	
	@Test
	public void testFindAll()
	{
		List<Avis> avisList= avisRepository.findAll();
		assertThat(avisList).isNotNull();
		assertThat(avisList).isNotEmpty();
		assertThat(avisList).hasSize(3);
		log.info(avisList.toString());
	}
}
