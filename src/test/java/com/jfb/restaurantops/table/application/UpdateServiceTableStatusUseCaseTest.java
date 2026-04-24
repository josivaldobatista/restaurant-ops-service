package com.jfb.restaurantops.table.application;

import com.jfb.restaurantops.common.exception.ResourceNotFoundException;
import com.jfb.restaurantops.table.api.request.UpdateServiceTableStatusRequest;
import com.jfb.restaurantops.table.api.response.ServiceTableResponse;
import com.jfb.restaurantops.table.domain.enums.ServiceTableStatus;
import com.jfb.restaurantops.table.domain.model.ServiceTable;
import com.jfb.restaurantops.table.domain.repository.ServiceTableRepository;
import com.jfb.restaurantops.table.mapper.ServiceTableMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateServiceTableStatusUseCaseTest {

    @Mock
    private ServiceTableRepository serviceTableRepository;

    @Mock
    private ServiceTableMapper serviceTableMapper;

    @InjectMocks
    private UpdateServiceTableStatusUseCase updateServiceTableStatusUseCase;

    @Test
    void shouldUpdateServiceTableStatus() {
        Long serviceTableId = 1L;
        ServiceTable serviceTable = ServiceTable.create(1, 4);

        UpdateServiceTableStatusRequest request =
                new UpdateServiceTableStatusRequest(ServiceTableStatus.OCCUPIED);

        ServiceTableResponse expectedResponse = new ServiceTableResponse(
                serviceTableId,
                1,
                4,
                ServiceTableStatus.OCCUPIED,
                Instant.now(),
                Instant.now()
        );

        when(serviceTableRepository.findById(serviceTableId)).thenReturn(Optional.of(serviceTable));
        when(serviceTableRepository.save(serviceTable)).thenReturn(serviceTable);
        when(serviceTableMapper.toResponse(serviceTable)).thenReturn(expectedResponse);

        ServiceTableResponse response = updateServiceTableStatusUseCase.execute(serviceTableId, request);

        assertThat(response).isEqualTo(expectedResponse);
        assertThat(serviceTable.getStatus()).isEqualTo(ServiceTableStatus.OCCUPIED);

        verify(serviceTableRepository).findById(serviceTableId);
        verify(serviceTableRepository).save(serviceTable);
        verify(serviceTableMapper).toResponse(serviceTable);
    }

    @Test
    void shouldNotUpdateServiceTableStatusWhenNotFound() {
        Long serviceTableId = 99L;
        UpdateServiceTableStatusRequest request =
                new UpdateServiceTableStatusRequest(ServiceTableStatus.OCCUPIED);

        when(serviceTableRepository.findById(serviceTableId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> updateServiceTableStatusUseCase.execute(serviceTableId, request))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Service table not found.");

        verify(serviceTableRepository).findById(serviceTableId);
        verify(serviceTableRepository, never()).save(any());
        verifyNoInteractions(serviceTableMapper);
    }
}