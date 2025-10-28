package com.snsolutions.vidaplus.services;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;


@Transactional(readOnly = true)

public abstract class AbstractCrudService<T, ID> implements CrudService<T, ID> {


	private final JpaRepository<T, ID> repository;


	protected AbstractCrudService(JpaRepository<T, ID> repository) {
		this.repository = repository;
	}


	@Override
	@Transactional
	public T save(T entity) {
		return repository.save(entity);
	}

	@Override
	@Transactional
	public Optional<T> update(ID id, T entity) {
        if (!repository.existsById(id)) {
            return Optional.empty(); 
        }
        T updatedEntity = repository.save(entity);
        return Optional.of(updatedEntity);
	}

	@Override
	public Optional<T> findById(ID id) {

		return repository.findById(id);
	}

	@Override
	public List<T> findAll() {
		return repository.findAll();
	}

	@Override
	@Transactional
	public void deleteById(ID id) {
		repository.deleteById(id);
	}

}
