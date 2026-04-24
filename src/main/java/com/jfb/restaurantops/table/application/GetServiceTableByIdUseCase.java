package com.jfb.restaurantops.table.application;

import com.jfb.restaurantops.common.exception.ResourceNotFoundException;
import com.jfb.restaurantops.table.api.response.ServiceTableResponse;
import com.jfb.restaurantops.table.domain.model.ServiceTable;
import com.jfb.restaurantops.table.domain.repository.ServiceTableRepository;
import com.jfb.restaurantops.table.mapper.ServiceTableMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetServiceTableByIdUseCase {

    private final ServiceTableRepository diningTableRepository;
    private final ServiceTableMapper diningTableMapper;

    @Transactional(readOnly = true)
    public ServiceTableResponse execute(Long id) {
        ServiceTable diningTable = diningTableRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dining table not found."));

        return diningTableMapper.toResponse(diningTable);
    }
}