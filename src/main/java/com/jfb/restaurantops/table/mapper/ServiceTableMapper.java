package com.jfb.restaurantops.table.mapper;

import com.jfb.restaurantops.table.api.response.ServiceTableResponse;
import com.jfb.restaurantops.table.domain.model.ServiceTable;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ServiceTableMapper {

    ServiceTableResponse toResponse(ServiceTable serviceTable);

    List<ServiceTableResponse> toResponseList(List<ServiceTable> serviceTables);
}