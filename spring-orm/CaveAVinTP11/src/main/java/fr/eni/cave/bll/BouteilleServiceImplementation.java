package fr.eni.cave.bll;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.eni.cave.bo.Bouteille;
import fr.eni.cave.bo.Couleur;
import fr.eni.cave.bo.Region;
import fr.eni.cave.dal.BouteilleRepository;
import fr.eni.cave.dal.CouleurRepository;
import fr.eni.cave.dal.RegionRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class BouteilleServiceImplementation implements BouteilleService {

	//private final ProprioRepository proprioRepository;
	private BouteilleRepository bRepository;
	private RegionRepository rRepository;
	private CouleurRepository cRepository;


	@Override
	public List<Bouteille> chargerToutesBouteilles() {
		return bRepository.findAll();
	}

	@Override
	public Bouteille chargerBouteilleParId(int idBouteille) {
		// Validation de l'identifiant
		if (idBouteille <= 0) {
			throw new RuntimeException("Identifiant n'existe pas");
		}

		final Optional<Bouteille> opt = bRepository.findById(idBouteille);
		if (opt.isPresent()) {
			return opt.get();
		}
		// Identifiant correspond à aucun enregistrement en base
		throw new RuntimeException("Aucune bouteille ne correspond");
	}

	@Override
	public List<Bouteille> chargerBouteillesParRegion(int idRegion) {
		final Region rDB = validerRegion(idRegion);

		final List<Bouteille> listeDB = bRepository.findByRegion(rDB);
		if (listeDB == null || listeDB.isEmpty()) {
			throw new RuntimeException("Aucune bouteille ne correspond");
		}
		return listeDB;
	}

	private Region validerRegion(int idRegion) {
		// Valider la Region
		if (idRegion <= 0) {
			throw new RuntimeException("Identifiant n'existe pas");
		}

		final Optional<Region> opt = rRepository.findById(idRegion);
		if (opt.isPresent()) {
			return opt.get();
		}
		// Identifiant correspond à aucun enregistrement en base
		throw new RuntimeException("Aucune région ne correspond");
	}

	@Override
	public List<Bouteille> chargerBouteillesParCouleur(int idCouleur) {
		final Couleur cDB = validerCouleur(idCouleur);

		final List<Bouteille> listeDB = bRepository.findByCouleur(cDB);
		if (listeDB == null || listeDB.isEmpty()) {
			throw new RuntimeException("Aucune bouteille ne correspond");
		}
		return listeDB;
	}

	private Couleur validerCouleur(int idCouleur) {
		// Valider la Couleur
		if (idCouleur <= 0) {
			throw new RuntimeException("Identifiant n'existe pas");
		}

		final Optional<Couleur> opt = cRepository.findById(idCouleur);
		if (opt.isPresent()) {
			return opt.get();
		}
		// Identifiant correspond à aucun enregistrement en base
		throw new RuntimeException("Aucune couleur de vin ne correspond");
	}

	@Override
	public void addBottle(Bouteille bottle) {
		ValiderBottle(bottle);
		try {
			bRepository.save(bottle);
		} catch (RuntimeException e) {
			throw new RuntimeException("Vin bottle data can not be saved."+bottle.toString());
		}

	}

	private void validStringNotNull(String data, String errMessage) {
		if (data == null || data.isBlank()) {
			throw new RuntimeException(errMessage);
		}
	}

	private void ValiderBottle(Bouteille bottle) {
		if (bottle == null) {
			throw new RuntimeException("Data for Vin bottle is null");
		}
		if (bottle.getRegion() == null) {
			throw new RuntimeException("Region for Vin bottle is null");
		}
		if (bottle.getCouleur() == null) {
			throw new RuntimeException("Color for Vin bottle is null");
		}
		Integer idColor= bottle.getCouleur().getId();
		if(idColor==null)
		{
			throw new RuntimeException("Color ID for Vin bottle is null");
		}
		Integer idRegion= bottle.getRegion().getId();
		if(idRegion==null)
		{
			throw new RuntimeException("Region ID for Vin bottle is null");
		}
		validStringNotNull(bottle.getNom(), "Name of the bottle is null");
		if (bottle.getPrix() <= 0) {
			throw new RuntimeException("Price for Vin bottle can not be negative");
		}
		if (bottle.getQuantite() <= 0) {
			throw new RuntimeException("Quantity for Vin bottle can not be negative");
		}
		Couleur cDB = validerCouleur(idColor);
		Region rDB = validerRegion(idRegion);
		
		bottle.setCouleur(cDB);
		bottle.setRegion(rDB);
		
	}

	@Override
	public void deletebottle(int id) {
		if(id<=0)
		{
			throw new RuntimeException("Id is invalid.");
		}
		try
		{
			bRepository.deleteById(id);
		}
		catch (RuntimeException e) {
			throw new RuntimeException("Bottle can not be Deleted.");
		}
	}


	

}
