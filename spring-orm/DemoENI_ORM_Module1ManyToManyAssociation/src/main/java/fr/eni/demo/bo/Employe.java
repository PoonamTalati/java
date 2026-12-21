package fr.eni.demo.bo;

import java.nio.channels.UnresolvedAddressException;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of= {"immatriculation"})
@ToString
@SuperBuilder
//@Data
@Entity
@Table(name="EMPLOYEE")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="DISCRI")
@DiscriminatorValue(value = "E")

public class Employe {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		@Column(name = "EMPLOYEE_ID")
		private int id;
		
		@OneToOne(cascade = CascadeType.ALL,orphanRemoval = true, fetch = FetchType.EAGER)
		@JoinColumn(name = "ADDRESS_ID")
		private Adresse address;
		@Column(name = "LAST_NAME", nullable = false, length = 90)
		private String nom;
		@Column(name = "FIRST_NAME", nullable = false, length = 90)
		private String prenom;
		@Column(name = "EMAIL",unique = true, nullable = false, length = 255)
		private String email;
		@Column(name = "EMPLOYEE_REGISTRATION",unique = true, nullable = false, length = 100)
		private String immatriculation;
		
		@Column(name = "HOME_PHONE_NUMBER", length = 12)
		private String numDom;
		
		@Column(name = "MOBILE_PHONE_NUMBER", length = 12)
		private String numPortable;
		
		@ManyToOne
		@JoinColumn(name="CIVILITY_ID")
		private Civilite civilite;
}
