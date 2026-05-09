package co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.jpa.entity;

import java.util.List;
import java.util.UUID;

import co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.jpa.VehicleJPARepository;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Customer")
public class CustomerJPAEntity {
	
	@Id
	@Column(name= "id")
	private UUID id;

	@ManyToOne
	@JoinColumn(name = "organization")
	private OrganizationJPAEntity organization;
	
	
	@Column(name= "names")
	private  String names;
	
	@Column(name= "email")
	private  String email;

	@ManyToOne
	@JoinColumn(name= "idType")
	private  IdTypeJPAEntity idType;
	
	@Column(name= "idNumber")
	private  String idNumber;
	
	@Column(name= "phone")
	private  String phoneNumber;
	
	@OneToMany(mappedBy= "owner")
	private List<VehicleJPAEntity> vehicles;

	private void setNames(String names) {
		this.names = names;
	}

	private String getNames() {
		return names;
	}

	public UUID getId() {
		return id;
	}

	public OrganizationJPAEntity getOrganization() {
		return organization;
	}

	public String getEmail() {
		return email;
	}

	public IdTypeJPAEntity getIdType() {
		return idType;
	}

	public String getIdNumber() {
		return idNumber;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	private void setId(UUID id) {
		this.id = id;
	}

	private void setOrganization(OrganizationJPAEntity organization) {
		this.organization = organization;
	}

	private void setEmail(String email) {
		this.email = email;
	}

	private void setIdType(IdTypeJPAEntity idType) {
		this.idType = idType;
	}

	private void setIdNumber(String idNumber) {
		this.idNumber = idNumber;
	}

	private void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	

}
