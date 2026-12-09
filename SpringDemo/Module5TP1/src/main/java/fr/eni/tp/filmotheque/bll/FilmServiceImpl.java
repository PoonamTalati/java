package fr.eni.tp.filmotheque.bll;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import fr.eni.tp.filmotheque.bo.Avis;
import fr.eni.tp.filmotheque.bo.Film;
import fr.eni.tp.filmotheque.bo.Genre;
import fr.eni.tp.filmotheque.bo.Participant;
import fr.eni.tp.filmotheque.dal.AvisDAO;
import fr.eni.tp.filmotheque.dal.FilmDAO;
import fr.eni.tp.filmotheque.dal.GenreDAO;
import fr.eni.tp.filmotheque.dal.ParticipantDAO;

@Service
@Primary
public class FilmServiceImpl implements FilmService {

	private final FilmDAO filmDAO;
	private final GenreDAO genreDAO;
	private final ParticipantDAO participantDAO;
	private final AvisDAO avisDAO;

	public FilmServiceImpl(FilmDAO filmDAO, GenreDAO genreDAO, ParticipantDAO participantDAO, AvisDAO avisDAO) {
		this.filmDAO = filmDAO;
		this.genreDAO = genreDAO;
		this.participantDAO = participantDAO;
		this.avisDAO = avisDAO;
	}

	@Override
	public List<Film> consulterFilms() {
		return filmDAO.findall();

	}

	@Override
	public Film consulterFilmParId(long id) {
		Film film = filmDAO.read(id);
		if (film != null) {
			film.setAvis(avisDAO.findByFilm(id));
		}
		return film;

	}

	@Override
	public List<Genre> consulterGenres() {
		return genreDAO.findall();
	}

	@Override
	public Genre consulterGenreParId(long id) {

		return genreDAO.read(id);
	}

	@Override
	public List<Participant> consulterParticipants() {

		return participantDAO.findall();
	}

	@Override
	public Participant consulterParticipantParId(long id) {

		return participantDAO.read(id);
	}

	@Override
	public void creerFilm(Film film) {
		filmDAO.create(film);

	}

	@Override
	public void publierAvis(Avis avis, long idFilm) {

		avisDAO.create(avis, idFilm);
	}

	@Override
	public List<Avis> consulterAvis(long idFilm) {

		return avisDAO.findByFilm(idFilm);
	}

	@Override
	public String consulterTitreFilm(long id) {

		return filmDAO.findTitre(id);
	}

}
