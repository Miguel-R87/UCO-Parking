package co.edu.uco.ucoparking.infrastructure.persistence.repository.entity;

import java.util.UUID;

public class VehicleTypeEntity {

	
	
	public class VehicleTypeJPAEntity {
		private UUID id;
		private  String name;
		
		private void setId(UUID id) {
			this.id = id;
		}
		private void setName(String name) {
			this.name = name;
		}
		public UUID getId() {
			return id;
		}
		public String getName() {
			return name;
		}
	

}
}
