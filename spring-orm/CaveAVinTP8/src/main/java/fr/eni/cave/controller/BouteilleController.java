package fr.eni.cave.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.eni.cave.bll.BouteilleService;
import fr.eni.cave.bo.Bouteille;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/caveavin/bouteilles")
public class BouteilleController {
	
	BouteilleService bottleService;
	
	@GetMapping
	public ResponseEntity<?> getAllBottle()
	{
		List<Bouteille> bottleList=bottleService.chargerToutesBouteilles();
		if(bottleList==null || bottleList.isEmpty())
		{
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(bottleList);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getBottleById(@PathVariable("id") String idbottle)
	{
		try
		{
			int id=Integer.parseInt(idbottle);
			Bouteille bottle=bottleService.chargerBouteilleParId(id);
			return ResponseEntity.ok(bottle);
		}
		catch (NumberFormatException e) {
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body("votre identifant n'est pas entier");
		}
		catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}		
	}
	@GetMapping("/Region/{id}")
	public ResponseEntity<?> getBottleByRegionId(@PathVariable("id") String idbottle)
	{
		try
		{
			int id=Integer.parseInt(idbottle);
			List<Bouteille> bottle=bottleService.chargerBouteillesParRegion(id);
			return ResponseEntity.ok(bottle);
		}
		catch (NumberFormatException e) {
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body("votre identifant n'est pas entier");
		}
		catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}		
	}
	@GetMapping("/Couleur/{id}")
	public ResponseEntity<?> getBottleByCouleurId(@PathVariable("id") String idbottle)
	{
		try
		{
			int id=Integer.parseInt(idbottle);
			List<Bouteille> bottle=bottleService.chargerBouteillesParCouleur(id);
			return ResponseEntity.ok(bottle);
		}
		catch (NumberFormatException e) {
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body("votre identifant n'est pas entier");
		}
		catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}		
	}
}
