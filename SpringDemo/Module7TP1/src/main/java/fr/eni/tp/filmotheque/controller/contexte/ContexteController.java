package fr.eni.tp.filmotheque.controller.contexte;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import fr.eni.tp.filmotheque.bll.ContexteService;
import fr.eni.tp.filmotheque.bo.Membre;

@Controller
@RequestMapping("/contexte")
@SessionAttributes("memberSession")
public class ContexteController {
	private ContexteService contextService;

	public ContexteController(ContexteService contextService) {
		this.contextService = contextService;
	}

	@GetMapping
	public String choiceContext() {
		return "contexte/view-choice";
	}

	@ModelAttribute("memberSession")
	public Membre load() {
		System.out.println("Loading Session for Member");
		return new Membre();
	}

	@GetMapping("/session")
	public String connection(
			@RequestParam(name = "email", required = false, defaultValue = "jtrillard@campus-eni.fr") String email,
			@ModelAttribute(name = "memberSession") Membre mSession) {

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

	@GetMapping("/cloture")
	public String finSession(SessionStatus status) {
		status.setComplete();
		return "redirect:/films";
	}
}
