package fr.eni.tp.filmotheque.dal;

import java.util.List;

import fr.eni.tp.filmotheque.bo.Participant;

public interface ParticipantDAO {
	public Participant read(long id);

	public List<Participant> findall();

	public List<Participant> findActeurs(long idFilm);

	public void createActeur(long idParticipant, long idFilm);
}
