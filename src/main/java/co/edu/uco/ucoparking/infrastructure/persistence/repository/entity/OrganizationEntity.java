package co.edu.uco.ucoparking.infrastructure.persistence.repository.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Id;

public class OrganizationEntity {
	
	private UUID id;
	private String name;
	public UUID getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	private void setId(UUID id) {
		this.id = id;
	}
	private void setName(String name) {
		this.name = name;
	}
	
	
}
