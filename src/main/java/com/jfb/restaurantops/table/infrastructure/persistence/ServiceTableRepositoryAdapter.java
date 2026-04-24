package com.jfb.restaurantops.table.infrastructure.persistence;

import com.jfb.restaurantops.table.domain.model.ServiceTable;
import com.jfb.restaurantops.table.domain.repository.ServiceTableRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ServiceTableRepositoryAdapter implements ServiceTableRepository {

    private final ServiceTablePersistenceRepository repository;

    @Override
    public ServiceTable save(ServiceTable serviceTable) {
        return repository.save(serviceTable);
    }

    @Override
    public Optional<ServiceTable> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<ServiceTable> findAll() {
        return repository.findAll();
    }

    @Override
    public boolean existsByNumber(Integer number) {
        return repository.existsByNumber(number);
    }
}