package fr.eni.tp.filmotheque.controller;

import java.util.List;

import org.springframework.stereotype.Component;

import fr.eni.tp.filmotheque.bll.FilmService;
import fr.eni.tp.filmotheque.bo.Film;

@Component
public class FilmController {

	private FilmService filmService;

	public FilmController(FilmService filmService) {
		this.filmService = filmService;
	}

	public void afficherFilms() {
		System.out.println("\nTous les films :");
		List<Film> films = filmService.consulterFilms();
		films.forEach(System.out::println);
	}
	
	public void afficherUnFilm(long id) {
		if(id > 0) {
			Film film = filmService.consulterFilmParId(id);
			if(film != null) {
				System.out.println(film);
			}else {
				System.out.println("Film inconnu");
			}
		}else {
			System.out.println("Identifiant inconnu");
		}
	}
}
