package fr.eni.cave.heritage;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import fr.eni.cave.bo.Client;
import fr.eni.cave.bo.Proprio;
import fr.eni.cave.bo.Utilisateur;
import fr.eni.cave.dal.ClientRepository;
import fr.eni.cave.dal.ProprioRepository;
import fr.eni.cave.dal.UtilisateurRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@DataJpaTest

public class TestHeritage {
	@Autowired
	private TestEntityManager entityManager;

	@Autowired
	UtilisateurRepository utilisateurRepository;

	@Autowired
	ProprioRepository proprioRepository;

	@Autowired
	ClientRepository clientRepository;

	@BeforeEach
	public void initDB() {
		List<Utilisateur> utilisateurs = new ArrayList<>();
		utilisateurs.add(Utilisateur
				.builder()
				.pseudo("harrisonford@email.fr")
				.password("IndianaJones3")
				.nom("Ford")
				.prenom("Harrison")
				.build());

		utilisateurs.add(Proprio
				.builder()
				.pseudo("georgelucas@email.fr")
				.password("Réalisateur&Producteur")
				.nom("Lucas")
				.prenom("George")
				.siret("12345678901234")
				.build());

		utilisateurs.add(Client
				.builder()
				.pseudo("natalieportman@email.fr")
				.password("MarsAttacks!")
				.nom("Portman")
				.prenom("Natalie")
				.build());

		// Contexte de la DB
		utilisateurs.forEach(e -> {
			entityManager.persist(e);
		});
	}

	@Test
	public void findAll_Users()
	{
		List<Utilisateur> users= utilisateurRepository.findAll();
		assertThat(users).isNotNull();
		assertThat(users).isNotEmpty();
		assertThat(users).hasSize(3);
		log.info(users.toString());
		
	}
	@Test
	public void findAll_Client()
	{
		List<Client> clients= clientRepository.findAll();
		assertThat(clients).isNotNull();
		assertThat(clients).isNotEmpty();
		assertThat(clients).hasSize(1);
		log.info(clients.toString());
		
	}
	@Test
	public void findAll_Owner()
	{
		List<Proprio> owners= proprioRepository.findAll();
		
		assertThat(owners).isNotNull();
		assertThat(owners).isNotEmpty();
		assertThat(owners).hasSize(1);
		log.info(owners.toString());
		
	}
}
