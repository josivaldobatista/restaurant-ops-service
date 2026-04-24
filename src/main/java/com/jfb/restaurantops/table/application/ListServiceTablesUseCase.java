package com.jfb.restaurantops.table.application;

import com.jfb.restaurantops.table.api.response.ServiceTableResponse;
import com.jfb.restaurantops.table.domain.repository.ServiceTableRepository;
import com.jfb.restaurantops.table.mapper.ServiceTableMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListServiceTablesUseCase {

    private final ServiceTableRepository diningTableRepository;
    private final ServiceTableMapper diningTableMapper;

    @Transactional(readOnly = true)
    public List<ServiceTableResponse> execute() {
        return diningTableMapper.toResponseList(diningTableRepository.findAll());
    }
}