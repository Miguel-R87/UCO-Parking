package co.edu.uco.ucoparking.infrastructure.persistence.repository.entity;

import java.util.UUID;


public class CustomerEntity {
	
	private UUID id;
	private OrganizationEntity organization;
	private  String names;
	private  String email;
	private  IdTypeEntity idType;
	private  String idNumber;
	private  String phoneNumber;
	public UUID getId() {
		return id;
	}
	public OrganizationEntity getOrganization() {
		return organization;
	}
	public String getNames() {
		return names;
	}
	public String getEmail() {
		return email;
	}
	public IdTypeEntity getIdType() {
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
	private void setOrganization(OrganizationEntity organization) {
		this.organization = organization;
	}
	private void setNames(String names) {
		this.names = names;
	}
	private void setEmail(String email) {
		this.email = email;
	}
	private void setIdType(IdTypeEntity idType) {
		this.idType = idType;
	}
	private void setIdNumber(String idNumber) {
		this.idNumber = idNumber;
	}
	private void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	
}
