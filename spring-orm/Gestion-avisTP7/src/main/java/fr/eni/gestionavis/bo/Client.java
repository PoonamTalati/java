package fr.eni.gestionavis.bo;

import org.springframework.data.mongodb.core.mapping.Field;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {
	@Field(name = "login")
	private String pseudo;
	@Field(name = "quantity_ordered")
	private int quantiteCommandee;
}
