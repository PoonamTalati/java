package fr.eni.demo.controller;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.eni.demo.bll.EmployeService;
import fr.eni.demo.bo.Employe;
import jakarta.validation.Valid;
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
	@GetMapping("/{id}")
	public ResponseEntity<?> getEmployeById(@PathVariable("id") String idEmp)
	{
		try
		{
			int id=Integer.parseInt(idEmp);
			Employe emp=employService.chargerUnEmployeParId(id);
			return ResponseEntity.ok(emp);
		}
		catch (NumberFormatException e) {
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body("votre identifant n'est pas entier");
		}
		catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
		
	}
	
	@PostMapping
	public ResponseEntity<?> addEmployee(@Valid @RequestBody Employe emp, BindingResult bindingresult)
	{
		/*if(bindingresult.hasErrors())
		{
			Map<String, String> errors = new LinkedHashMap<>();
	        for (FieldError error : bindingresult.getFieldErrors()) {
	            errors.put(error.getField(), error.getDefaultMessage());
	        }
	        return ResponseEntity.badRequest().body(errors);
		}*/
		
		try
		{
			employService.add(emp);
			return ResponseEntity.ok(emp);
		}
		catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(e.getMessage());
			
		}
	}
	
	
}
