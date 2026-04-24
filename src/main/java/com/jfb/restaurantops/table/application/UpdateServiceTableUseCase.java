package com.jfb.restaurantops.table.application;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.common.exception.ResourceNotFoundException;
import com.jfb.restaurantops.table.api.request.UpdateServiceTableRequest;
import com.jfb.restaurantops.table.api.response.ServiceTableResponse;
import com.jfb.restaurantops.table.domain.model.ServiceTable;
import com.jfb.restaurantops.table.domain.repository.ServiceTableRepository;
import com.jfb.restaurantops.table.mapper.ServiceTableMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateServiceTableUseCase {

    private final ServiceTableRepository diningTableRepository;
    private final ServiceTableMapper diningTableMapper;

    @Transactional
    public ServiceTableResponse execute(Long id, UpdateServiceTableRequest request) {
        ServiceTable diningTable = diningTableRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service table not found."));

        boolean anotherTableAlreadyUsesNumber = diningTableRepository.existsByNumber(request.number())
                && !diningTable.getNumber().equals(request.number());

        if (anotherTableAlreadyUsesNumber) {
            throw new BusinessException("A service table with this number already exists.");
        }

        diningTable.update(request.number(), request.capacity());

        ServiceTable updatedDiningTable = diningTableRepository.save(diningTable);
        return diningTableMapper.toResponse(updatedDiningTable);
    }
}