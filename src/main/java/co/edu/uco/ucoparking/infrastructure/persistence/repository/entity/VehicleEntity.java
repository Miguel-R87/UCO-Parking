package co.edu.uco.ucoparking.infrastructure.persistence.repository.entity;

import java.util.UUID;

import co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.jpa.entity.CustomerJPAEntity;

public class VehicleEntity {
	
	private UUID id;
	private  String plate;
	private  VehicleTypeEntity vehicleType;
	private  CustomerJPAEntity owner;
	public UUID getId() {
		return id;
	}
	public String getPlate() {
		return plate;
	}
	public VehicleTypeEntity getVehicleType() {
		return vehicleType;
	}
	public CustomerJPAEntity getOwner() {
		return owner;
	}
	private void setId(UUID id) {
		this.id = id;
	}
	private void setPlate(String plate) {
		this.plate = plate;
	}
	private void setVehicleType(VehicleTypeEntity vehicleType) {
		this.vehicleType = vehicleType;
	}
	private void setOwner(CustomerJPAEntity owner) {
		this.owner = owner;
	}
	
	
}
