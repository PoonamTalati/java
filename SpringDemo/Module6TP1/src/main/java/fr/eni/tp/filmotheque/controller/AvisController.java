package fr.eni.tp.filmotheque.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import fr.eni.tp.filmotheque.bll.FilmService;
import fr.eni.tp.filmotheque.bo.Avis;
import fr.eni.tp.filmotheque.bo.Film;
import fr.eni.tp.filmotheque.bo.Membre;
import fr.eni.tp.filmotheque.exceptions.BusinessException;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/avis")
@SessionAttributes("memberSession")
public class AvisController {

	private FilmService filmService;

	public AvisController(FilmService filmService) {
		super();
		this.filmService = filmService;
	}

	@GetMapping("/{idFilm}/creer")
	public String creatAvis(@PathVariable("idFilm") long id, Model model) {

		Film consulterFilmParId = filmService.consulterFilmParId(id);
		model.addAttribute("titre", consulterFilmParId.getTitre());
		model.addAttribute("idFilm", consulterFilmParId.getId());
		model.addAttribute("avis", new Avis());
		// model.addAttribute("films", consulterFilmParId);
		return "view-cree-avis.html";
	}



	@PostMapping("/{idFilm}/creer")
	public String creatAvisDetails(@PathVariable("idFilm") long id, @Valid @ModelAttribute("avis") Avis avis,
			BindingResult bindingResult, @ModelAttribute("memberSession") Membre memberSession, Model model) {

		if (memberSession == null || memberSession.getId() <= 0) {
			return "redirect:/films";
		}

		if (bindingResult.hasErrors()) {
			preparerFormulaireAvis(id, avis, model);
			return "view-cree-avis.html";
		}

		Membre auteur = new Membre(memberSession.getId(), memberSession.getNom(), memberSession.getPrenom(),
				memberSession.getPseudo(), memberSession.getMotDePasse(), memberSession.isAdmin());
		avis.setMembre(auteur);

		try {
			filmService.publierAvis(avis, id);
			return "redirect:/films";
		} catch (BusinessException e) {
			if (e.getClefsExternalisations() != null) {
				e.getClefsExternalisations()
						.forEach(key -> bindingResult.addError(new ObjectError("globalError", key)));
			}
			preparerFormulaireAvis(id, avis, model);
			return "view-cree-avis.html";
		}
	}

	private void preparerFormulaireAvis(long idFilm, Avis avis, Model model) {
		Film consulterFilmParId = filmService.consulterFilmParId(idFilm);
		model.addAttribute("titre", consulterFilmParId.getTitre());
		model.addAttribute("idFilm", consulterFilmParId.getId());
		model.addAttribute("avis", avis);
	}


}
