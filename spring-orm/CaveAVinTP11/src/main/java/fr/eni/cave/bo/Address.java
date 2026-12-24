package fr.eni.cave.bo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
@Table(name="CAV_ADDRESS")
//@Embeddable
public class Address {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="ID", nullable = false)
	private Integer id;
	
	@Column(name="STREET", nullable = false, length = 250)
	private String rue;
	
	@Column(name="POSTAL_CODE", nullable = false, length = 5)
	private String postal_code;
	
	@Column(name="CITY", nullable = false, length = 150)
	private String city;
	
}
