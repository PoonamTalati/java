package fr.eni.cave.bo;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of= {"pseudo"})
@Builder
@ToString(of= {"nom","prenom","pseudo"})

@Entity
@Table(name="CLIENT")

public class Client {
	
	@Id
	@Column(name="LOGIN", nullable = false, length = 100)
	private String pseudo;
	@Column(name="PASSWORD", nullable = false, length = 12)
	private String password;
	@Column(name="LAST_NAME", nullable = false, length = 100)
	private String nom;
	@Column(name="FIRST_NAME", nullable = false, length = 100)
	private String prenom;
	
	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
	@JoinColumn(name="ADDRESS_id")
	private Address address;
}
