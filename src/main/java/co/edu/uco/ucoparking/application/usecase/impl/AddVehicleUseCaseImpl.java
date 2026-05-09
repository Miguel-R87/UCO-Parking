package co.edu.uco.ucoparking.application.usecase.impl;

import org.springframework.stereotype.Service;

import co.edu.uco.ucoparking.application.usecase.AddVehicleUseCase;
import co.edu.uco.ucoparking.features.vehicle.addvehicle.application.usecase.domain.AddVehicleDomain;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.CustomerRepository;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.entity.VehicleEntity;

@Service
public class AddVehicleUseCaseImpl  implements AddVehicleUseCase{

	private CustomerRepository customerRepository;
    private VehicleRepository vehicleRepository;
	
public AddVehicleUseCaseImpl(CustomerRepository customer) {
this.customerRepository = customerRepository;
this.vehicleRepository = vehicleRepository;
}


 @Override
 public void execute(AddVehicleDomain data) {
	 
	 
	 //AddVehicleDomain --->VehicleEntity --Mapper
	 VehicleEntity vehicleEntity=null;
	 vehicleRepository.create(vehicleEntity);
	 return null;

}
}