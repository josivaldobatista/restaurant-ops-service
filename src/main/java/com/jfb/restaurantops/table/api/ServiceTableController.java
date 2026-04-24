package com.jfb.restaurantops.table.api;

import com.jfb.restaurantops.table.api.request.CreateServiceTableRequest;
import com.jfb.restaurantops.table.api.request.UpdateServiceTableRequest;
import com.jfb.restaurantops.table.api.request.UpdateServiceTableStatusRequest;
import com.jfb.restaurantops.table.api.response.ServiceTableResponse;
import com.jfb.restaurantops.table.application.CreateServiceTableUseCase;
import com.jfb.restaurantops.table.application.GetServiceTableByIdUseCase;
import com.jfb.restaurantops.table.application.ListServiceTablesUseCase;
import com.jfb.restaurantops.table.application.UpdateServiceTableStatusUseCase;
import com.jfb.restaurantops.table.application.UpdateServiceTableUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tables")
@RequiredArgsConstructor
public class ServiceTableController {

    private final CreateServiceTableUseCase createServiceTableUseCase;
    private final GetServiceTableByIdUseCase getServiceTableByIdUseCase;
    private final ListServiceTablesUseCase listServiceTablesUseCase;
    private final UpdateServiceTableUseCase updateServiceTableUseCase;
    private final UpdateServiceTableStatusUseCase updateServiceTableStatusUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServiceTableResponse create(@Valid @RequestBody CreateServiceTableRequest request) {
        return createServiceTableUseCase.execute(request);
    }

    @GetMapping("/{id}")
    public ServiceTableResponse getById(@PathVariable Long id) {
        return getServiceTableByIdUseCase.execute(id);
    }

    @GetMapping
    public List<ServiceTableResponse> list() {
        return listServiceTablesUseCase.execute();
    }

    @PutMapping("/{id}")
    public ServiceTableResponse update(@PathVariable Long id, @Valid @RequestBody UpdateServiceTableRequest request) {
        return updateServiceTableUseCase.execute(id, request);
    }

    @PatchMapping("/{id}/status")
    public ServiceTableResponse updateStatus(@PathVariable Long id,
                                             @Valid @RequestBody UpdateServiceTableStatusRequest request) {
        return updateServiceTableStatusUseCase.execute(id, request);
    }
}