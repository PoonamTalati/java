package fr.eni.tp.filmotheque.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import fr.eni.tp.filmotheque.bll.FilmService;
import fr.eni.tp.filmotheque.bo.Participant;

@Component
public class StringToParticipantConverter implements Converter<String, Participant> {

	private final FilmService filmService;

	public StringToParticipantConverter(FilmService filmService) {
		this.filmService = filmService;
	}

	@Override
	public Participant convert(String source) {
		if (source == null || source.isBlank()) {
			return null;
		}
		long id = Long.parseLong(source);
		return filmService.consulterParticipantParId(id);
	}
}
