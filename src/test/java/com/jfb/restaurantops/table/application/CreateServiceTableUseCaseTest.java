package com.jfb.restaurantops.table.application;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.table.api.request.CreateServiceTableRequest;
import com.jfb.restaurantops.table.api.response.ServiceTableResponse;
import com.jfb.restaurantops.table.domain.enums.ServiceTableStatus;
import com.jfb.restaurantops.table.domain.model.ServiceTable;
import com.jfb.restaurantops.table.domain.repository.ServiceTableRepository;
import com.jfb.restaurantops.table.mapper.ServiceTableMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateServiceTableUseCaseTest {

    @Mock
    private ServiceTableRepository serviceTableRepository;

    @Mock
    private ServiceTableMapper serviceTableMapper;

    @InjectMocks
    private CreateServiceTableUseCase createServiceTableUseCase;

    @Test
    void shouldCreateServiceTable() {
        CreateServiceTableRequest request = new CreateServiceTableRequest(1, 4);

        ServiceTable savedServiceTable = ServiceTable.create(1, 4);

        ServiceTableResponse expectedResponse = new ServiceTableResponse(
                1L,
                1,
                4,
                ServiceTableStatus.AVAILABLE,
                Instant.now(),
                Instant.now()
        );

        when(serviceTableRepository.existsByNumber(1)).thenReturn(false);
        when(serviceTableRepository.save(any(ServiceTable.class))).thenReturn(savedServiceTable);
        when(serviceTableMapper.toResponse(savedServiceTable)).thenReturn(expectedResponse);

        ServiceTableResponse response = createServiceTableUseCase.execute(request);

        assertThat(response).isEqualTo(expectedResponse);

        ArgumentCaptor<ServiceTable> captor = ArgumentCaptor.forClass(ServiceTable.class);
        verify(serviceTableRepository).save(captor.capture());

        ServiceTable capturedServiceTable = captor.getValue();

        assertThat(capturedServiceTable.getNumber()).isEqualTo(1);
        assertThat(capturedServiceTable.getCapacity()).isEqualTo(4);
        assertThat(capturedServiceTable.getStatus()).isEqualTo(ServiceTableStatus.AVAILABLE);

        verify(serviceTableRepository).existsByNumber(1);
        verify(serviceTableRepository).save(any(ServiceTable.class));
        verify(serviceTableMapper).toResponse(savedServiceTable);
    }

    @Test
    void shouldNotCreateServiceTableWhenNumberAlreadyExists() {
        CreateServiceTableRequest request = new CreateServiceTableRequest(1, 4);

        when(serviceTableRepository.existsByNumber(1)).thenReturn(true);

        assertThatThrownBy(() -> createServiceTableUseCase.execute(request))
                .isInstanceOf(BusinessException.class)
                .hasMessage("A service table with this number already exists.");

        verify(serviceTableRepository).existsByNumber(1);
        verify(serviceTableRepository, never()).save(any(ServiceTable.class));
        verifyNoInteractions(serviceTableMapper);
    }
}