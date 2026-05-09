package co.edu.uco.ucoparking.infrastructure.persistence.repository.adapter.sql.jpa;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import co.edu.uco.ucoparking.features.vehicle.addvehicle.application.mapper.CustomerJPAMapper;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.CustomerRepository;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.entity.CustomerEntity;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.jpa.CustomerJPARepository;
import co.edu.uco.ucoparking.infrastructure.persistence.repository.sql.jpa.entity.CustomerJPAEntity;

@Repository
public class CustomerJPARepositoryAdapter implements CustomerRepository {

	private CustomerJPARepository repository;
	private CustomerJPAMapper mapper;

	public CustomerJPARepositoryAdapter(
			CustomerJPARepository repository,
			CustomerJPAMapper mapper) {

		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public void create(CustomerEntity entity) {

		CustomerJPAEntity jpaEntity = mapper.ToJPA(entity);

		repository.save(jpaEntity);
	}

	@Override
	public void update(UUID id, CustomerEntity entity) {

		CustomerJPAEntity jpaEntity = mapper.ToJPA(entity);

		repository.save(jpaEntity);
	}

	@Override
	public void delete(UUID id) {

		repository.deleteById(id);
	}

	@Override
	public List<CustomerEntity> findAll() {

		return repository.findAll()
				.stream()
				.map(mapper::ToEntity)
				.toList();
	}

	@Override
	public List<CustomerEntity> findByFilter(CustomerEntity filter) {

		return null;
	}

	@Override
	public CustomerEntity findById(UUID id) {

		CustomerJPAEntity jpaEntity = repository.findById(id)
				.orElse(null);

		if (jpaEntity == null) {
			return null;
		}

		return mapper.ToEntity(jpaEntity);
	}

}