package fr.eni.demo.bll;

import java.util.List;

import org.springframework.stereotype.Service;

//import org.springframework.stereotype.Service;

import fr.eni.demo.bo.Formateur;
import fr.eni.demo.dal.FormateurDAO;
@Service
public class FormateurServiceImpl implements FormateurService {
	private FormateurDAO formateurDAO;
	
	public FormateurServiceImpl(FormateurDAO formateurDAO) {
		this.formateurDAO = formateurDAO;
	}
	
	@Override
	public Formateur findByEmail(String emailFormateur) {
	    return formateurDAO.read(emailFormateur);
	}

	@Override
	public List<Formateur> getFormateurs() {
		return formateurDAO.findAll();
	}
}
