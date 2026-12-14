package fr.eni.tp.filmotheque.bll;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import fr.eni.tp.filmotheque.bo.Membre;
import fr.eni.tp.filmotheque.dal.MembreDAO;

@Service
@Primary
public class ContextServiceImpl implements ContexteService {

	private MembreDAO membreDAO;

	public ContextServiceImpl(MembreDAO membreDAO) {
		super();
		this.membreDAO = membreDAO;
	}

	@Override
	public Membre charger(String email) {

		return membreDAO.read(email);
	}

	@Override
	public List<Membre> getAllMembre() {

		return membreDAO.findall();
	}

}
