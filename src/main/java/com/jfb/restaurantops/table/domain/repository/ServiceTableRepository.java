package com.jfb.restaurantops.table.domain.repository;

import com.jfb.restaurantops.table.domain.model.ServiceTable;

import java.util.List;
import java.util.Optional;

public interface ServiceTableRepository {

    ServiceTable save(ServiceTable serviceTable);

    Optional<ServiceTable> findById(Long id);

    List<ServiceTable> findAll();

    boolean existsByNumber(Integer number);

}