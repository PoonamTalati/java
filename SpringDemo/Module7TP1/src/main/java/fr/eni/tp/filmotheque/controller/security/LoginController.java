package fr.eni.tp.filmotheque.controller.security;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;

import fr.eni.tp.filmotheque.bll.ContexteService;
import fr.eni.tp.filmotheque.bo.Membre;

@Controller
@SessionAttributes("memberSession")
public class LoginController {

	private ContexteService contextService;

	public LoginController(ContexteService contextService) {
		this.contextService = contextService;
	}

	@GetMapping("/login")
	String getLogin() {
		return "login";
	}

	@ModelAttribute("memberSession")
	public Membre load() {
		System.out.println("Loading Session for Member");
		return new Membre();
	}

	@GetMapping("/session")
	public String chargerMembreEnSession(@ModelAttribute(name = "memberSession") Membre mSession, Principal principal) {

		String email = principal.getName();
		final Membre acharge = contextService.charger(email);
		if (acharge != null) {
			mSession.setAdmin(acharge.isAdmin());
			mSession.setId(acharge.getId());
			mSession.setNom(acharge.getNom());
			mSession.setPrenom(acharge.getPrenom());
			mSession.setPseudo(acharge.getPseudo());
		} else {
			mSession.setAdmin(false);
			mSession.setId(0);
			mSession.setNom(null);
			mSession.setPrenom(null);
			mSession.setPseudo(null);
		}

		return "redirect:/films";
	}

	@GetMapping
	public String choiceContext() {
		return "redirect:/films";
	}

}
