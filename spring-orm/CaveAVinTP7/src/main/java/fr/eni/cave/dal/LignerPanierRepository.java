package fr.eni.cave.dal;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.eni.cave.bo.LignePanier;

public interface LignerPanierRepository extends JpaRepository<LignePanier, Integer> {

}
