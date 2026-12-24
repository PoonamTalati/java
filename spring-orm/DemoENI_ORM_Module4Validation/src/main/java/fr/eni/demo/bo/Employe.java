package fr.eni.demo.bo;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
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
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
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
@Inheritance(strategy = InheritanceType.JOINED)

public class Employe {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		@Column(name = "EMPLOYEE_ID")
		private int id;
		
		@OneToOne(cascade = CascadeType.ALL,orphanRemoval = true, fetch = FetchType.EAGER)
		@JoinColumn(name = "ADDRESS_ID")
		@NotNull(message="Address can not be null")
		@Valid
		private Adresse address;
		
		
		@Column(name = "LAST_NAME", nullable = false, length = 90)
		@NotBlank(message="Last Name can not be null")
		@Size(max=90, message="Last Name can not exceed more than 90")
		private String nom;
		
		
		@Column(name = "FIRST_NAME", nullable = false, length = 90)
		@NotBlank(message="First Name can not be null")
		@Size(max=90, message="First Name can not exceed more than 90")
		private String prenom;
		
		
		@Column(name = "EMAIL",unique = true, nullable = false, length = 255)
		@NotBlank(message="Email can not be null")
		@Size(max=255, message="Email  can not exceed more than 255")
		@Email(message = "Invalid Email Address")
		private String email;
		
		@Column(name = "EMPLOYEE_REGISTRATION",unique = true, nullable = false, length = 100)
		@NotBlank(message="EMPLOYEE_REGISTRATION can not be null")
		@Size(max=100, message="EMPLOYEE_REGISTRATION  can not exceed more than 100")
		private String immatriculation;
		
		@Column(name = "HOME_PHONE_NUMBER", length = 12)
		@NotBlank(message="HOME PHONE NUMBER can not be null")
		@Size(max=12, message="HOME PHONE NUMBER  can not exceed more than 12")
		private String numDom;
		
		@Column(name = "MOBILE_PHONE_NUMBER", length = 12)
		@NotBlank(message="MOBILE PHONE NUMBER can not be null")
		@Size(max=12, message="MOBILE PHONE NUMBER  can not exceed more than 12")
		private String numPortable;
		
		@ManyToOne
		@JoinColumn(name="CIVILITY_ID")
		@NotNull(message = "CIVILITY ID can not be null.")
		private Civilite civilite;
}
