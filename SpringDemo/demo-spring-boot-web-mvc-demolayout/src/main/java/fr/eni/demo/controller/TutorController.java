package fr.eni.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import fr.eni.demo.bll.FormateurService;
import fr.eni.demo.bo.Formateur;

@Controller
@RequestMapping("/formateurs")
public class TutorController {
	
	private FormateurService formateurService;
	
	
	public TutorController(FormateurService formateurService) {

		this.formateurService = formateurService;
	}
	@GetMapping
	public String displayTutors(Model model)
	{
	    List lstFormateurs = formateurService.getFormateurs();
	    System.out.println("Nb formateurs: " + lstFormateurs.size());
	    model.addAttribute("testMsg", "CONTROLLER_REACHED");
	    model.addAttribute("formateurs", lstFormateurs);
	    return "view-tutors";
	}
	@GetMapping("/detail")
	public String detailFormateurParParametre(
			@RequestParam(name = "email",required = false,defaultValue = "coach@campus-eni.fr")
			String emailTutor, Model model)
	{
		System.out.println("The Parameter from RequestParam email is : "+emailTutor);
		Formateur fromattuer=formateurService.findByEmail(emailTutor);
		model.addAttribute("formateur", fromattuer);
		return "view-tutor-detail";
	}
	
	@PostMapping("/detail")
	public String mettreAJourFormateur(
			@RequestParam(name = "email",required = true) String email,
			@RequestParam(name = "nom",required = true) String nom,
			@RequestParam(name = "prenom",required = true) String prenom
			)
	{
        System.out.println("Les paramètres");
        System.out.println("Email - " + email);
        System.out.println("Nom - " + nom);
        System.out.println("Prenom - " + prenom);
        return "redirect:/formateurs";	
		//return "view-tutors";		
	}
	
	@GetMapping("/detail/data")
	public String mettreAJourFormateurdata(
			@RequestParam(name = "email",required = true) String email,
			@RequestParam(name = "nom",required = true) String nom,
			@RequestParam(name = "prenom",required = true) String prenom
			)
	{
        System.out.println("Les paramètres");
        System.out.println("Email - " + email);
        System.out.println("Nom - " + nom);
        System.out.println("Prenom - " + prenom);
     
        return "redirect:/formateurs";	
	}
	
	@GetMapping({"/detail/variable/", "/detail/variable/{email}"})
	public String detailFormateurParVariable(
			@PathVariable(name="email",required = false)
			String emailTutor
			)
	{
        if(emailTutor == null) {
        	emailTutor = "coach@campus-eni.fr";
        }
        System.out.println("La variable - " + emailTutor);
        return "redirect:/formateurs";
	}

}
