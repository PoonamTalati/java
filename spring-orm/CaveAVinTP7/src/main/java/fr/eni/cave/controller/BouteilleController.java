package fr.eni.cave.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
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
	
}
