package fr.eni.cave.dal;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import fr.eni.cave.bo.Client;
import fr.eni.cave.bo.Panier;

public interface PanierRepository extends JpaRepository<Panier, Integer> {
	
	
	@Query("SELECT p FROM Panier p WHERE p.client = :client AND p.numCommande is null")
	List<Panier> findPaniersWithJPQL(@Param("client") Client client);
	
	@Query(
		    value = "SELECT p.* FROM Cart p WHERE p.CLIENT_ID = :idClient AND p.ORDER_NUMBER IS NOT NULL",
		    nativeQuery = true
		)
		List<Panier> findCommandesWithSQL(@Param("idClient") String idClient);
	
	List<Panier> findByNumCommandeNullAndClient(@Param("client") Client client);
	
	
			
			
}
