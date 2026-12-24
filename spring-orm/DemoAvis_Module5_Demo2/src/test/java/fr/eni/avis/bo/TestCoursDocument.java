package fr.eni.avis.bo;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import fr.eni.avis.dal.CoursRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
class TestCoursDocument {

	@Autowired
	CoursRepository coursRepository;

	@Test
	void test_save_cours() {
		String coursId = "M360"; 
		Cours cours = Cours 
				.builder() 
				.reference(coursId) 
				.filiere("Développement") 
				.titre("Java Frameworks - API Web") 
				.duree(10) 
				.build(); 
		coursRepository.save(cours);
		

		//Vérification en base
		Optional<Cours> opt = coursRepository.findById(coursId);
		assertThat(opt).isNotNull();
		assertThat(opt.isPresent()).isTrue();
		
		Cours coursDB = opt.get();
		assertThat(coursDB).isNotNull();
		assertThat(coursDB.getTitre()).isNotNull();
		assertThat(coursDB.getDuree()).isEqualTo(10);
		
		log.info(coursDB.toString());
	}
}
