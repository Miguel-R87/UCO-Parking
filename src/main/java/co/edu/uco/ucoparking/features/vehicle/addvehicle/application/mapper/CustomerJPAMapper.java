package co.edu.uco.ucoparking.features.vehicle.addvehicle.application.mapper;

import org.mapstruct.Mapper;

import co.edu.uco.ucoparking.crosscutting.mapper.JPAMapper;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.entity.CustomerEntity;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.jpa.entity.CustomerJPAEntity;

@Mapper(componentModel = "spring")
public interface CustomerJPAMapper
extends JPAMapper<CustomerJPAEntity, CustomerEntity> {
}
