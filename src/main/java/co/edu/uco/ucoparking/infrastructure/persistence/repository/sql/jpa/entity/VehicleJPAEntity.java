package co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.jpa.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Vehicle")
public class VehicleJPAEntity {
	
				@Id
			@Column(name= "id")
			private UUID id;
			
			@Column(name= "plate")
			private  String plate;
           
			@ManyToOne
			@JoinColumn(name= "vehicleType")
			private  VehicleTypeJPAEntity vehicleType;
       
			@ManyToOne
			@JoinColumn(name= "owner")
			private  CustomerJPAEntity owner;

			public UUID getId() {
				return id;
			}

			public String getPlate() {
				return plate;
			}

			public VehicleTypeJPAEntity getVehicleType() {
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

			private void setVehicleType(VehicleTypeJPAEntity vehicleType) {
				this.vehicleType = vehicleType;
			}

			private void setOwner(CustomerJPAEntity owner) {
				this.owner = owner;
			}
			
		
	}


