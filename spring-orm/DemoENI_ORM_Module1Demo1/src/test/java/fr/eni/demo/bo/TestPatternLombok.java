package fr.eni.demo.bo;

import static org.assertj.core.api.Assertions.assertThat;

import org.apache.commons.logging.Log;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import lombok.extern.slf4j.Slf4j;

@SpringBootTest
@Slf4j
public class TestPatternLombok {

	@Test
	void test_patternbuilder_AllAttribute()
	{
		Employer annelise= Employer.builder()
				.id(1)
				.nom("Baille")
				.prenom("Anne-Lise")
				.immatriculation("FR-156265")
				.numDom("0752431124")
				.numPortable("56894512")
				.build();
		
		log.info("Testing all parameter: " +annelise.toString());
		assertThat(annelise.getNom()).isEqualTo("Baille");
		assertThat(annelise.getPrenom()).isEqualTo("Anne-Lise");
		assertThat(annelise.getNumDom()).isEqualTo("0752431124");
		
	}

	@Test
	void test_patternbuilder_WithSomeAttribute()
	{
		Employer annelise= Employer.builder()
				.id(1)
				.nom("Baille")
				.prenom("Anne-Lise")
				.immatriculation("FR-156265")
				.numDom("0752431124")
				.build();
		
		log.info("Testing all parameter: " +annelise.toString());
		assertThat(annelise.getNom()).isEqualTo("Baille");
		assertThat(annelise.getPrenom()).isEqualTo("Anne-Lise");
		assertThat(annelise.getNumDom()).isEqualTo("0752431124");
		
	}
}
