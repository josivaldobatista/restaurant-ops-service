package com.jfb.restaurantops.table.infrastructure.persistence;

import com.jfb.restaurantops.table.domain.model.ServiceTable;
import org.springframework.data.jpa.repository.JpaRepository;

interface ServiceTablePersistenceRepository extends JpaRepository<ServiceTable, Long> {

    boolean existsByNumber(Integer number);
}