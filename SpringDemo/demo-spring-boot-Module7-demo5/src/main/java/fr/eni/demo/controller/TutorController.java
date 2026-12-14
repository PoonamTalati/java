package fr.eni.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import fr.eni.demo.bll.CoursService;
import fr.eni.demo.bll.FormateurService;
import fr.eni.demo.bo.Cours;
import fr.eni.demo.bo.Formateur;
import fr.eni.demo.exceptions.BusinessException;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/formateurs")
@SessionAttributes({ "coursSession" })
public class TutorController {

	private FormateurService formateurService;
	private CoursService coursService;

	public TutorController(FormateurService formateurService, CoursService coursService) {

		this.formateurService = formateurService;
		this.coursService = coursService;
	}


	@ModelAttribute("coursSession")
	public List<Cours> chargerCoursSession() {
		System.out.println("Session is Loading for course");
		return coursService.getCours();
	}

	@PostMapping("/cours")
	public String ajouterCours(@RequestParam(name = "email", required = true) String email,
			@RequestParam(name = "idCours", required = true) String id) {
		long idCours = Long.parseLong(id);
		formateurService.updateCoursFormateur(email, idCours);
		return "redirect:/formateurs/detail?email=" + email;
	}

	@GetMapping
	public String displayTutors(Model model) {
		List lstFormateurs = formateurService.getFormateurs();
		System.out.println("Nb formateurs: " + lstFormateurs.size());
		model.addAttribute("testMsg", "CONTROLLER_REACHED");
		model.addAttribute("formateurs", lstFormateurs);
		return "view-tutors";
	}

	@GetMapping("/detail")
	public String detailFormateurParParametre(
			@RequestParam(name = "email", required = false, defaultValue = "coach@campus-eni.fr") String emailTutor,
			Model model) {
		System.out.println("The Parameter from RequestParam email is : " + emailTutor);
		Formateur fromattuer = formateurService.findByEmail(emailTutor);
		model.addAttribute("formateur", fromattuer);
		return "view-tutor-detail";
	}

	
	@PostMapping("/detail")
	public String mettreAJourFormateur(@Valid @ModelAttribute("formateur") Formateur f, BindingResult bindingresult) {
		System.out.println("Les paramètres: " + f);
		if (bindingresult.hasErrors()) {
			return "view-tutor-detail";
		} else {
			try {
				formateurService.update(f);
				return "redirect:/formateurs";
			} catch (BusinessException e) {
				e.getClefsExternalisations().forEach(key -> {
					ObjectError obj = new ObjectError("globalError", key);
					bindingresult.addError(obj);

				});
				return "view-tutor-detail";
			}
		}

	}

	@GetMapping("/detail/data")
	public String mettreAJourFormateurdata(@RequestParam(name = "email", required = true) String email,
			@RequestParam(name = "nom", required = true) String nom,
			@RequestParam(name = "prenom", required = true) String prenom) {
		System.out.println("Les paramètres");
		System.out.println("Email - " + email);
		System.out.println("Nom - " + nom);
		System.out.println("Prenom - " + prenom);

		return "redirect:/formateurs";
	}

	@GetMapping({ "/detail/variable/", "/detail/variable/{email}" })
	public String detailFormateurParVariable(@PathVariable(name = "email", required = false) String emailTutor) {
		if (emailTutor == null) {
			emailTutor = "coach@campus-eni.fr";
		}
		System.out.println("La variable - " + emailTutor);
		return "redirect:/formateurs";
	}

	@GetMapping("/creer")
	public String creeeFormatueur(Model model) {
		Formateur formateur = new Formateur();
		model.addAttribute("formateur", formateur);
		return "view-formateur-creer";
	}

	@PostMapping("/creer")
	public String creerFormateur(@Valid @ModelAttribute("formateur") Formateur formateur, BindingResult bindingresult) {

		if (bindingresult.hasErrors()) {
			return "view-formateur-creer";

		} else {
		
			try {
				formateurService.add(formateur);
				return "redirect:/formateurs";
			} catch (BusinessException e) {
				e.getClefsExternalisations().forEach(key ->
					{
						ObjectError obj=new ObjectError("globalError", key);
						bindingresult.addError(obj);
					});
					return "view-formateur-creer";
			}

		}

	}




}
