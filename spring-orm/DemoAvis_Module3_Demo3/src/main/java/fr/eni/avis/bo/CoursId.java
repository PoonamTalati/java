package fr.eni.avis.bo;

import java.io.Serializable;

import org.springframework.data.mongodb.core.mapping.Field;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CoursId implements Serializable {
	private static final long serialVersionUID=1L;
	 
	private String reference;
	
	@Field(name = "computerScience_course")
	private String filiere;
}
