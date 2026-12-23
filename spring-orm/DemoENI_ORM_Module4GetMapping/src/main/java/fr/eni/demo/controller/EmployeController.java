package fr.eni.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.eni.demo.bll.EmployeService;
import fr.eni.demo.bo.Employe;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/eniecole/employe")
public class EmployeController {


	private EmployeService employService;
	
	/*public List<Employe> getAllEmploye()
	{
		List<Employe> employList= employService.getAll();
		return employList;
	}*/
	@GetMapping
	public ResponseEntity<?> getAllEmployee()
	{
		List<Employe> employList= employService.getAll();
		//List<Employe> employList= new ArrayList<>();
		if(employList==null || employList.isEmpty())
		{
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(employList);
	}
}
