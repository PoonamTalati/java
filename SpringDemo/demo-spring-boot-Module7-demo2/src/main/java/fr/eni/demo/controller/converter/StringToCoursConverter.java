package fr.eni.demo.controller.converter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import fr.eni.demo.bll.CoursService;
import fr.eni.demo.bo.Cours;

@Component
public class StringToCoursConverter implements Converter<String, Cours> {

	private CoursService courService;

	@Override
	public Cours convert(String id) {
		int theid = Integer.parseInt(id);
		return courService.findById(theid);

	}

	@Autowired
	public void setCourService(CoursService courService) {
		System.out.println("StringToCoursConverter - setCoursService");
		this.courService = courService;
	}

}
