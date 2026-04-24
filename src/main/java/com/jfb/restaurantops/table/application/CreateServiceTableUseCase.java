package com.jfb.restaurantops.table.application;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.table.api.request.CreateServiceTableRequest;
import com.jfb.restaurantops.table.api.response.ServiceTableResponse;
import com.jfb.restaurantops.table.domain.model.ServiceTable;
import com.jfb.restaurantops.table.domain.repository.ServiceTableRepository;
import com.jfb.restaurantops.table.mapper.ServiceTableMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateServiceTableUseCase {

    private final ServiceTableRepository serviceTableRepository;
    private final ServiceTableMapper serviceTableMapper;

    @Transactional
    public ServiceTableResponse execute(CreateServiceTableRequest request) {
        if (serviceTableRepository.existsByNumber(request.number())) {
            throw new BusinessException("A service table with this number already exists.");
        }

        ServiceTable serviceTable = ServiceTable.create(
                request.number(),
                request.capacity()
        );

        ServiceTable savedServiceTable = serviceTableRepository.save(serviceTable);
        return serviceTableMapper.toResponse(savedServiceTable);
    }
}