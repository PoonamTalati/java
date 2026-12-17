package fr.eni.demo.bo.stagiarie;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Table(name="STUDENT_DATA")
@Entity
public class DonneesPerso {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(nullable = false,unique = true, length = 255)
	private Integer id;
	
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

	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
	@JoinColumn(name="STUDENT_ID")
	
	private EtudiantEni etudiantEni;
}
