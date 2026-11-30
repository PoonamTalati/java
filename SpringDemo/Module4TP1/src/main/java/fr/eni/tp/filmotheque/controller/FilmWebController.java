package fr.eni.tp.filmotheque.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import fr.eni.tp.filmotheque.bll.FilmService;
import fr.eni.tp.filmotheque.bo.Film;


@Controller
@RequestMapping("/films")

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
		
}
