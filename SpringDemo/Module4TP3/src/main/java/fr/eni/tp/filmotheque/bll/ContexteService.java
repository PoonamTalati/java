package fr.eni.tp.filmotheque.bll;

import fr.eni.tp.filmotheque.bo.Membre;

public interface ContexteService {
	public Membre charger(String email);
}
