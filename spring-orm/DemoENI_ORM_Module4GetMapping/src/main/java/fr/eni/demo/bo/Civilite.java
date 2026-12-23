package fr.eni.demo.bo;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@Table(name = "CIVILITY")
public class Civilite {
	@Id
	@Column(name = "CIVILITY_ID", length = 3)
	private String clef;
	@Column(name = "LABEL", unique = true, length = 50)
	private String libelle;
}