package fr.eni.demo.bo.stagiarie;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
@Table(name="STUDENT_ENI")

public class EtudiantEni {
	
	@Id
	@Column(name="REGISTRATION_NO",nullable = false,unique = true, length = 82)
	private String immatriculation;
	
	@Column(nullable = false,unique = true, length = 255)
	private String email;
	
	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
	@JoinColumn(name = "DONNEES_PERSO_ID")
	@ToString.Exclude
	@EqualsAndHashCode.Exclude
	private DonneesPerso donnePerso;
	
	@ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name="CLASS_ID")
	@ToString.Exclude
	private Promo promo;
	
	
}
