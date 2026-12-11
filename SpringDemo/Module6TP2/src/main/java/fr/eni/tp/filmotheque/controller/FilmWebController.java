package fr.eni.tp.filmotheque.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import fr.eni.tp.filmotheque.bll.FilmService;
import fr.eni.tp.filmotheque.bo.Film;
import fr.eni.tp.filmotheque.bo.Genre;
import fr.eni.tp.filmotheque.bo.Membre;
import fr.eni.tp.filmotheque.bo.Participant;
import fr.eni.tp.filmotheque.exceptions.BusinessException;


@Controller
@RequestMapping("/films")
//Step 1 Create Session Attributes
@SessionAttributes({ "genreSession", "memberSession" })

public class FilmWebController {
		private FilmService filmService;

		public FilmWebController(FilmService filmService) {
			this.filmService = filmService;
		}
		@GetMapping
		public String getListofFilms(Model m)
		{
			List<Film> consulterFilms = filmService.consulterFilms();
			m.addAttribute("films", consulterFilms);
			return "view-films";			
		}
		
		@GetMapping("/details")
		public String getFilm(
				@RequestParam(name="id",required = false,defaultValue = "1")
				long id, Model model)
		{
		
			Film consulterFilmParId = filmService.consulterFilmParId(id);
			 model.addAttribute("films", consulterFilmParId);
			 return "view-films-details";
		}	
		
		// Step 2: Create method to get list of genre in session
		@ModelAttribute("genreSession")
		public List<Genre> changeGenreSession() {
			// System.out.println("Loading Session");
			return filmService.consulterGenres();
		}

		@ModelAttribute("participantsEnSession")
		public List<Participant> chargerParticipantsList() {
			System.out.println("Loading Session");
			return filmService.consulterParticipants();
		}

		@GetMapping("/creer")
		public String creerFilm(Model model, @ModelAttribute(name = "memberSession") Membre mSession) {
			if (mSession != null && mSession.getId() > 0 && mSession.isAdmin()) {
				model.addAttribute("film", new Film());
				return "view-films-genre-form";
			} else {
				return "redirect:/films";
			}

		}

		@ModelAttribute("memberSession")
		public Membre chargerMembreSession() {
			return new Membre();
		}

		@PostMapping("/creer")
		public String creerFilmData(
				// @Valid
				@ModelAttribute("film") Film film, BindingResult bindingresult,

				Model model, @ModelAttribute(name = "memberSession") Membre mSession) {

			if (mSession != null && mSession.getId() > 0 && mSession.isAdmin()) {
				if (bindingresult.hasErrors()) {
					return "view-films-genre-form";
				} else {
					try {
						filmService.creerFilm(film);
						model.addAttribute("film", film);
						return "redirect:/films";
					} catch (BusinessException e) {
						e.getClefsExternalisations().forEach(key -> {
							ObjectError error = new ObjectError("globalError", key);
							bindingresult.addError(error);

						});
						return "view-films-genre-form";
					}
				}
			} else {
				return "redirect:/films";
			}


		}

}
