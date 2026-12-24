package fr.eni.gestionavis.requatage;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import fr.eni.gestionavis.bo.Avis;
import fr.eni.gestionavis.bo.Client;
import fr.eni.gestionavis.bo.vin.Bouteille;
import fr.eni.gestionavis.bo.vin.BouteilleId;
import fr.eni.gestionavis.dal.AvisRepository;
import fr.eni.gestionavis.dal.BouteilleRepository;
import fr.eni.gestionavis.dal.ClientRepository;
import lombok.extern.slf4j.Slf4j;

@SpringBootTest
@Slf4j
public class TestRequestQuery {

	@Autowired
	AvisRepository avisRepository;
	
	@Autowired
	BouteilleRepository bottleRepository;
	
	@Autowired
	ClientRepository clientRepository;
	
	void insertion_bottleAndClient() {
		BouteilleId bottleid =BouteilleId
				.builder()
				.idBouteille(2298)
				.idRegion(5)
				.idColeur(1)
				.build();
		
		BouteilleId bottleid1 =BouteilleId
				.builder()
				.idBouteille(1001)
				.idRegion(3)
				.idColeur(2)
				.build();
		
		List<Bouteille> listofbottle= new  ArrayList<>();
		listofbottle.add( Bouteille
				.builder()
				.id(bottleid)
				.nom("Vin Blanc ENI")
				.build());
		listofbottle.add( Bouteille
				.builder()
				.id(bottleid1)
				.nom("Rose Vin ENI")
				.build());
		listofbottle.add( Bouteille
				.builder()
				.id(bottleid)
				.nom("Rouge Vin ENI")
				.build());
		
		List<Client> listofClient=new ArrayList<>();
		listofClient.add(Client.builder().pseudo("bobeponge@email.fr").quantiteCommandee(1).build());
		listofClient.add(Client.builder().pseudo("poonam@email.fr").quantiteCommandee(5).build());
		listofClient.add(Client.builder().pseudo("pratik@email.fr").quantiteCommandee(3).build());
		
		listofClient.forEach(client->{
			clientRepository.save(client);
		});
		
		listofbottle.forEach(bootle->{
			bottleRepository.save(bootle);
		});
	
	}
	
//	@Test
//	public void insertIntoDatabase()
//	{
//		
//		//insertion_bottleAndClient();
//		List<Bouteille> bottleList= bottleRepository.findAll();
//		assertThat(bottleList).isNotNull();
//		assertThat(bottleList).hasSize(2);
//		
//		List<Client> clientList=clientRepository.findAll();
//		assertThat(clientList).isNotNull();
//		assertThat(clientList).hasSize(3);
//		
//		
//		List<Avis> listofAvis=new ArrayList<>();
//		listofAvis.add(Avis
//				.builder()
//				.note(4)
//				.commentaire("Vin délicieux")
//				.date(LocalDateTime.now())
//				.client(clientList.get(0))
//				.bouteille(bottleList.get(0))
//				.build());
//		
//		listofAvis.add(Avis
//				.builder()
//				.note(2)
//				.commentaire("Vin délicieux")
//				.date(LocalDateTime.now())
//				.client(clientList.get(1))
//				.bouteille(bottleList.get(1))
//				.build());
//		
//		listofAvis.add(Avis
//				.builder()
//				.note(3)
//				.commentaire("Vin délicieux")
//				.date(LocalDateTime.now())
//				.client(clientList.get(0))
//				.bouteille(bottleList.get(0))
//				.build());
//		
//		listofAvis.forEach(avis->{
//			avisRepository.save(avis);
//		});
//	
//		List<Avis> avisDb=avisRepository.findAll();
//		assertThat(avisDb).isNotNull();
//		assertThat(avisDb).isNotEmpty();
//		assertThat(avisDb).hasSize(3);
//	}
//	


	@Test
	void test01_findByNoteCoursGretarthan() {
		List<Avis> avisDb=avisRepository.findAll();
		assertThat(avisDb).isNotNull();
		assertThat(avisDb).isNotEmpty();
		assertThat(avisDb).hasSize(3);
	
		
		List<Avis> listeAvis = avisRepository.findByNoteGreaterThan(2);
		assertThat(listeAvis).isNotNull();
		assertThat(listeAvis.size()).isEqualTo(2);
		log.info("Le nombre d'Avis avec une note greater than = 2 est de : " + listeAvis.size());
	}
	
	@Test
	void test01_findByNoteCoursLessThan() {
		List<Avis> avisDb=avisRepository.findAll();
		assertThat(avisDb).isNotNull();
		assertThat(avisDb).isNotEmpty();
		assertThat(avisDb).hasSize(3);
	
		
		List<Avis> listeAvis = avisRepository.findByNoteLessThan(4);
		assertThat(listeAvis).isNotNull();
		assertThat(listeAvis).hasSize(2);
		log.info("Le nombre d'Avis avec une note greater than = 2 est de : " + listeAvis.size());
	}
	@Test
	void test01_findByNoteCours() {
	
		
		List<Avis> listeAvis = avisRepository.findByNoteLessThan(4);
		assertThat(listeAvis).isNotNull();
		assertThat(listeAvis.size()).isGreaterThan(1);
		log.info("Le nombre d'Avis avec une note greater than = 2 est de : " + listeAvis.size());
	}
}
