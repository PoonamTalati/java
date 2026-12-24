package fr.eni.cave.dal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.lang.System.Logger;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import fr.eni.cave.bo.Address;
import fr.eni.cave.bo.Client;
import lombok.extern.slf4j.Slf4j;

@DataJpaTest
@Slf4j
public class TestClientRepository {
	@Autowired
	private TestEntityManager entityManager;
	
	@Autowired
	private ClientRepository clientRepository;
	
	
	@Test
	public void test_save() {
		
		final Client client= 
				Client.builder()
				.pseudo("bobeponge@email.fr")
				.nom("Eponge")
				.prenom("Bob")
				.password("123456")
				.build();
		
		final Address address= Address.builder()
				.city("Nantes")
				.postal_code("44000")
				.rue("61 Quai Ferdinand Favre")
				.build();
		
		client.setAddress(address);
		final Client data=clientRepository.save(client);
		
	
		log.info(data.toString());
		assertThat(data).isNotNull();
		assertThat(data).isEqualTo(client);
		assertThat(data.getAddress()).isNotNull();
		assertThat(data.getAddress().getId()).isGreaterThan(0);
		
	}
	@Test
	public void test_delete() {
		
		final Client client= 
				Client.builder()
				.pseudo("bobeponge@email.fr")
				.nom("Eponge")
				.prenom("Bob")
				.password("123456")
				.build();
		
		final Address address= Address.builder()
				.city("Nantes")
				.postal_code("44000")
				.rue("61 Quai Ferdinand Favre")
				.build();
		
		client.setAddress(address);
		
		entityManager.persist(client);
		entityManager.flush();
		log.info(client.toString());
		client.setAddress(null);
		
		clientRepository.delete(client);
		
		Client clientdb=entityManager.find(Client.class, client.getPseudo());
		assertNull(clientdb);
		
		Address addressDB=entityManager.find(Address.class, address.getId());
		assertNull(addressDB);
	}
}
