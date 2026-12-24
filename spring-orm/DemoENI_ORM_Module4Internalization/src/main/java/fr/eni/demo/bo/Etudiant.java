package fr.eni.demo.bo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
@EqualsAndHashCode

@Data
@Entity
@Table(name="STUDENT")
@IdClass(EtudiantPK.class)

public class Etudiant {
	@Id
	@Column(nullable = false,unique = true, length = 255)
	private String email;
	@Column(name = "STUDENT_REGISTRATION", nullable = false, unique = true, length = 100)
	private String immatriculation;
	@Column(name = "LAST_NAME", nullable = false, length = 90)
	private String nom; 
	@Column(name = "FIRST_NAME", nullable = false, length = 150)
	private String prenom; 
	@Column(name = "HOME_PHONE_NUMBER", length = 12) 
	private String numDom; 
	@Column(name = "CELL_NUMBER", length = 12) 
	private String numPortable; 
	@Column(name="PERSONAL_EMAIL", nullable = false, length = 255) 
	private String emailPersonnel;

}
