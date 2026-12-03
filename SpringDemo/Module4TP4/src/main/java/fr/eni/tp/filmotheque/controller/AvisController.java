package fr.eni.tp.filmotheque.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import fr.eni.tp.filmotheque.bll.FilmService;
import fr.eni.tp.filmotheque.bo.Avis;
import fr.eni.tp.filmotheque.bo.Film;
import fr.eni.tp.filmotheque.bo.Membre;

@Controller
@RequestMapping("/avis")
@SessionAttributes("memberSession")
public class AvisController {

	private FilmService filmService;

	public AvisController(FilmService filmService) {
		super();
		this.filmService = filmService;
	}

	@GetMapping("/creer")
	public String creatAvis(@RequestParam(name = "idFilm", required = false) long id, Model model) {

		Film consulterFilmParId = filmService.consulterFilmParId(id);
		model.addAttribute("titre", consulterFilmParId.getTitre());
		model.addAttribute("idFilm", consulterFilmParId.getId());
		// model.addAttribute("films", consulterFilmParId);
		return "view-cree-avis.html";
	}

	@PostMapping("/creer")
	public String creatAvisDetails(@RequestParam(name = "note", required = false, defaultValue = "1") int note,
			@RequestParam(name = "commentaire", required = false, defaultValue = "1") String commentaire,
			@RequestParam(name = "idFilm", required = true) int idFilm,
			@ModelAttribute("memberSession") Membre memberSession
			) {

				Membre auteur = new Membre(memberSession.getId(), memberSession.getNom(), memberSession.getPrenom(),
						memberSession.getPseudo(), memberSession.getMotDePasse(), memberSession.isAdmin());
				Avis avis = new Avis(note, commentaire, auteur);
				filmService.publierAvis(avis, idFilm);
				// consulterFilmParId.getAvis().add(avis);
				return "redirect:/films";
	}

}
