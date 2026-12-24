package fr.eni.cave.controller;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.eni.cave.bll.BouteilleService;
import fr.eni.cave.bo.Bouteille;
import jakarta.validation.Valid;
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
	
	@PostMapping
	public ResponseEntity<?> addBottle(@Valid @RequestBody Bouteille bottle, BindingResult bindingResult)
	{
		if (bindingResult.hasErrors()) {
		    Map<String, String> errors = new LinkedHashMap<>();
		    bindingResult.getFieldErrors()
		            .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));
		    return ResponseEntity.badRequest().body(errors);
		}
		
		if(bottle==null)
		{
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body("Bottle data is obligatory");
		}
		if(bottle.getId()!=null)
		{
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body("Bottle data is not possible to save");
		}
		
		try
		{
			bottleService.addBottle(bottle);
			return ResponseEntity.ok(bottle);
		}
		catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(e.getMessage());
			
		}
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteBottle(@PathVariable("id") String id)
	{
		int idBottle=0;
		if(id==null)
		{
			 return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body("id can not be null");
		}
		
		try
		{
			 idBottle=Integer.parseInt(id);
		}
		catch (NumberFormatException e) {
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(e.getMessage());
		}
		
		try
		{
			bottleService.deletebottle(idBottle);
			return ResponseEntity.ok("Bottle id:"+idBottle+" has been sucessfully deleted.");
		}
		catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(e.getMessage());
		}
	}
	
	@PutMapping
	public ResponseEntity<?> updateBottle(@RequestBody Bouteille  bottle) {
		try {
			if (bottle == null || bottle.getId() == null || bottle.getId() <= 0) {
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body("La bouteille et l'identifiant sont obligatoires");
			}
			bottleService.addBottle(bottle);
			return ResponseEntity.ok(bottle);
			} catch (RuntimeException e) {
			// Erreur BLL ou DAL
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(e.getMessage());
			}
		
	}
}
