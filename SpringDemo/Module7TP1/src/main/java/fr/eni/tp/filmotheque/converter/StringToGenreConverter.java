package fr.eni.tp.filmotheque.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import fr.eni.tp.filmotheque.bll.FilmService;
import fr.eni.tp.filmotheque.bo.Genre;

@Component
public class StringToGenreConverter implements Converter<String, Genre> {

	private final FilmService filmService;

	public StringToGenreConverter(FilmService filmService) {
		this.filmService = filmService;
	}

	@Override
	public Genre convert(String source) {
		if (source == null || source.isBlank()) {
			return null;
		}
		long id = Long.parseLong(source);
		return filmService.consulterGenreParId(id);
	}
}