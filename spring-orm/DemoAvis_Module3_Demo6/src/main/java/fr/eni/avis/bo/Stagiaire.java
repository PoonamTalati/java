package fr.eni.avis.bo;

import org.springframework.data.mongodb.core.mapping.Field;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Stagiaire {
	@Field(name = "student_registration")
	private String immatriculation;
	
	@Field(name = "class_id")
	private String promotion;
}
