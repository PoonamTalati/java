package fr.eni.tp.filmotheque.bll;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import fr.eni.tp.filmotheque.bo.Avis;
import fr.eni.tp.filmotheque.bo.Film;
import fr.eni.tp.filmotheque.bo.Genre;
import fr.eni.tp.filmotheque.bo.Membre;
import fr.eni.tp.filmotheque.bo.Participant;
import fr.eni.tp.filmotheque.dal.AvisDAO;
import fr.eni.tp.filmotheque.dal.FilmDAO;
import fr.eni.tp.filmotheque.dal.GenreDAO;
import fr.eni.tp.filmotheque.dal.ParticipantDAO;
import fr.eni.tp.filmotheque.exceptions.BusinessCode;
import fr.eni.tp.filmotheque.exceptions.BusinessException;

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
		BusinessException be = new BusinessException();
		if (id <= 0) {
			be.add(BusinessCode.VALIDATION_FILM_ID_INCONNU);
			throw be;
		}
		Film film = filmDAO.read(id);
		if (film == null) {
			be.add(BusinessCode.VALIDATION_FILM_INCONNU);
			throw be;
		}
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
		BusinessException be = new BusinessException();
		if (id <= 0) {
			be.add(BusinessCode.VALIDATION_FILM_ID_INCONNU);
			throw be;
		}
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
	@Transactional
	public void creerFilm(Film film) {

		BusinessException be = new BusinessException();
		if (!validerFilm(film, be)) {
			be.add(BusinessCode.BLL_FILM_CREER_ERREUR);
			throw be;
		}
		boolean isValid = true;
		isValid &= validerTitre(film.getTitre(), be);
		isValid &= validerAnnee(film.getAnnee(), be);
		isValid &= validerSynopsis(film.getSynopsis(), be);
		isValid &= validerDuree(film.getDuree(), be);
		isValid &= validerActeur(film.getActeurs(), be);
		isValid &= validerGenre(film.getGenre(), be);
		isValid &= validerRealisateru(film.getRealisateur(), be);
		if (isValid) {
			filmDAO.create(film);
			//Test for film
			/*
			 * Participant fauxActeur = new Participant(); fauxActeur.setId(999999L); // ID
			 * that does not exist in PARTICIPANT table
			 * participantDAO.createActeur(fauxActeur.getId(), film.getId());
			 */
			
			if (film.getActeurs() != null) {
				for (Participant acteur : film.getActeurs()) {
					if (acteur != null) {
						participantDAO.createActeur(acteur.getId(), film.getId());
					}
				}
			}
		} else {
			be.add(BusinessCode.BLL_FILM_CREER_ERREUR);
			throw be;
		}


	}


	@Override
	public void publierAvis(Avis avis, long idFilm) {

		BusinessException be = new BusinessException();
		if (!validerAvis(avis, be)) {
			be.add(BusinessCode.BLL_AVIS_CREER_ERREUR);
			throw be;
		}
		boolean isValid = true;
		boolean filmExists = validerFilmExistant(idFilm, be);
		isValid &= validerNote(avis.getNote(), be);
		isValid &= validerCommentarie(avis.getCommentaire(), be);
		isValid &= validerFilmID(idFilm, be);

		if (avis.getMembre() == null) {
			be.add(BusinessCode.VALIDATION_AVIS_MEMBRE_NULL);
			isValid = false;
		} else {
			long idMembre = avis.getMembre().getId();
			boolean membreIdOk = validerMembreID(idMembre, be);
			isValid &= membreIdOk;
			if (membreIdOk && filmExists) {
				isValid &= validerUniqueAvis(idMembre, idFilm, be);
			}
		}

		if (isValid) {
			avisDAO.create(avis, idFilm);

		} else {
			be.add(BusinessCode.BLL_AVIS_CREER_ERREUR);
			throw be;
		}


	}

	@Override
	public List<Avis> consulterAvis(long idFilm) {

		return avisDAO.findByFilm(idFilm);
	}

	@Override
	public String consulterTitreFilm(long id) {

		return filmDAO.findTitre(id);
	}

	private boolean validerTitre(String titre, BusinessException be) {
		if (titre == null || titre.isBlank()) {
			be.add(BusinessCode.VALIDATION_FILM_TITRE_BLANK);
			return false;
		}
		if (titre.length() > 250) {
			be.add(BusinessCode.VALIDATION_FILM_TITRE_LENGTH);
			return false;
		}
		return true;
	}

	private boolean validerSynopsis(String synopsis, BusinessException be) {
		if (synopsis == null || synopsis.isBlank()) {
			be.add(BusinessCode.VALIDATION_FILM_SYNOPSIS_BLANK);
			return false;
		}
		if (synopsis.strip().length() < 20 || synopsis.length() > 250) {
			be.add(BusinessCode.VALIDATION_FILM_SYNOPSIS_LENGTH);
			return false;
		}
		return true;
	}

	private boolean validerDuree(int duree, BusinessException be) {
		if (duree < 1) {
			be.add(BusinessCode.VALIDATION_FILM_DUREE);
			return false;
		}

		return true;
	}

	private boolean validerAnnee(int annee, BusinessException be) {
		if (annee < 1990) {
			be.add(BusinessCode.VALIDATION_FILM_ANNEE_LENGTH);
			return false;
		}

		return true;
	}

	public boolean validerMemberConnect(Membre memberConnecte, BusinessException be) {
		if (memberConnecte == null) {
			be.add(BusinessCode.VALIDATION_MEMBRE);
			return false;
		}
		if (!memberConnecte.isAdmin()) {
			be.add(BusinessCode.VALIDATION_MEMBRE_ADMIN);
			return false;
		}
		return true;
	}

	private boolean validerMembreAuthentifie(Membre memberConnecte, BusinessException be) {
		if (memberConnecte == null) {
			be.add(BusinessCode.VALIDATION_MEMBRE);
			return false;
		}
		return true;
	}

	private boolean validerFilmExistant(long idFilm, BusinessException be) {
		if (idFilm <= 0) {
			be.add(BusinessCode.VALIDATION_FILM_ID_INCONNU);
			return false;
		}
		if (filmDAO.read(idFilm) == null) {
			be.add(BusinessCode.VALIDATION_FILM_INCONNU);
			return false;
		}
		return true;
	}

	public boolean validerGenre(Genre genre, BusinessException be) {
		if (genre == null) {
			be.add(BusinessCode.VALIDATION_FILM_GENRE_BLANK);
			return false;
		}
		if (genre.getId() <= 0 || genreDAO.read(genre.getId()) == null) {
			be.add(BusinessCode.VALIDATION_FILM_GENRE_INCONNU);
			return false;
		}
		return true;
	}

	public boolean validerRealisateru(Participant realisteur, BusinessException be) {
		if (realisteur == null) {
			be.add(BusinessCode.VALIDATION_FILM_REALISATUER_BLANK);
			return false;
		}
		if (realisteur.getId() <= 0 || participantDAO.read(realisteur.getId()) == null) {
			be.add(BusinessCode.VALIDATION_FILM_REALISATUER_ID_INCONNU);
			return false;
		}
		return true;
	}

	public boolean validerMembreID(long membreid, BusinessException be) {

		if (membreid <= 0) {
			be.add(BusinessCode.VALIDATION_AVIS_MEMBRE_ID_INCONNU);
			return false;
		}
		return true;
	}

	public boolean validerFilmID(long id_film, BusinessException be) {

		if (id_film <= 0) {
			be.add(BusinessCode.VALIDATION_FILM_ID_INCONNU);
			return false;
		}
		return true;
	}

	public boolean validerActeur(List<Participant> acteurs, BusinessException be) {
		if (acteurs == null || acteurs.isEmpty()) {

			return true;
		}
		boolean allValid = true;
		for (Participant acteur : acteurs) {
			if (acteur == null || acteur.getId() <= 0 || participantDAO.read(acteur.getId()) == null) {
				be.add(BusinessCode.VALIDATION_FILM_ACTEUR_ID_INCONNU);
				allValid = false;
			}
		}

		return allValid;
	}

	private boolean validerNote(int note, BusinessException be) {
		if (note < 0 || note > 5) {
			be.add(BusinessCode.VALIDATION_AVIS_NOTE);
			return false;
		}
		return true;
	}

	private boolean validerCommentarie(String commentaire, BusinessException be) {
		if (commentaire == null || commentaire.isBlank()) {
			be.add(BusinessCode.VALIDATION_AVIS_COMMENTAIRE_BLANK);
			return false;
		}
		if (commentaire.strip().length() < 1 || commentaire.length() > 250) {
			be.add(BusinessCode.VALIDATION_AVIS_COMMENTAIRE_LENGTH);
			return false;
		}
		return true;
	}

	private boolean validerFilm(Film film, BusinessException be) {
		if (film == null) {
			be.add(BusinessCode.VALIDATION_FILM_NULL);
			return false;
		}
		return true;
	}

	private boolean validerAvis(Avis avis, BusinessException be) {
		if (avis == null) {
			be.add(BusinessCode.VALIDATION_AVIS_NULL);
			return false;
		}
		return true;
	}

	private boolean validerUniqueAvis(long idmembre, long idFilm, BusinessException be) {
		int count = avisDAO.uniqueAvis(idmembre, idFilm);
		if (count > 0) {
			be.add(BusinessCode.VALIDATION_AVIS_UNIQUE);
			return false;
		}
		return true;
	}


}
