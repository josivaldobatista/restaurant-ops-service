package com.jfb.restaurantops.table.application;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.common.exception.ResourceNotFoundException;
import com.jfb.restaurantops.table.api.request.UpdateServiceTableRequest;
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
class UpdateServiceTableUseCaseTest {

    @Mock
    private ServiceTableRepository serviceTableRepository;

    @Mock
    private ServiceTableMapper serviceTableMapper;

    @InjectMocks
    private UpdateServiceTableUseCase updateServiceTableUseCase;

    @Test
    void shouldUpdateServiceTable() {
        Long serviceTableId = 1L;
        ServiceTable serviceTable = ServiceTable.create(1, 4);

        UpdateServiceTableRequest request = new UpdateServiceTableRequest(2, 6);

        ServiceTableResponse expectedResponse = new ServiceTableResponse(
                serviceTableId,
                2,
                6,
                ServiceTableStatus.AVAILABLE,
                Instant.now(),
                Instant.now()
        );

        when(serviceTableRepository.findById(serviceTableId)).thenReturn(Optional.of(serviceTable));
        when(serviceTableRepository.existsByNumber(2)).thenReturn(false);
        when(serviceTableRepository.save(serviceTable)).thenReturn(serviceTable);
        when(serviceTableMapper.toResponse(serviceTable)).thenReturn(expectedResponse);

        ServiceTableResponse response = updateServiceTableUseCase.execute(serviceTableId, request);

        assertThat(response).isEqualTo(expectedResponse);
        assertThat(serviceTable.getNumber()).isEqualTo(2);
        assertThat(serviceTable.getCapacity()).isEqualTo(6);

        verify(serviceTableRepository).findById(serviceTableId);
        verify(serviceTableRepository).existsByNumber(2);
        verify(serviceTableRepository).save(serviceTable);
        verify(serviceTableMapper).toResponse(serviceTable);
    }

    @Test
    void shouldUpdateServiceTableKeepingSameNumber() {
        Long serviceTableId = 1L;
        ServiceTable serviceTable = ServiceTable.create(1, 4);

        UpdateServiceTableRequest request = new UpdateServiceTableRequest(1, 6);

        ServiceTableResponse expectedResponse = new ServiceTableResponse(
                serviceTableId,
                1,
                6,
                ServiceTableStatus.AVAILABLE,
                Instant.now(),
                Instant.now()
        );

        when(serviceTableRepository.findById(serviceTableId)).thenReturn(Optional.of(serviceTable));
        when(serviceTableRepository.existsByNumber(1)).thenReturn(true);
        when(serviceTableRepository.save(serviceTable)).thenReturn(serviceTable);
        when(serviceTableMapper.toResponse(serviceTable)).thenReturn(expectedResponse);

        ServiceTableResponse response = updateServiceTableUseCase.execute(serviceTableId, request);

        assertThat(response).isEqualTo(expectedResponse);
        assertThat(serviceTable.getNumber()).isEqualTo(1);
        assertThat(serviceTable.getCapacity()).isEqualTo(6);

        verify(serviceTableRepository).findById(serviceTableId);
        verify(serviceTableRepository).existsByNumber(1);
        verify(serviceTableRepository).save(serviceTable);
        verify(serviceTableMapper).toResponse(serviceTable);
    }

    @Test
    void shouldNotUpdateServiceTableWhenNotFound() {
        Long serviceTableId = 99L;
        UpdateServiceTableRequest request = new UpdateServiceTableRequest(2, 6);

        when(serviceTableRepository.findById(serviceTableId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> updateServiceTableUseCase.execute(serviceTableId, request))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Service table not found.");

        verify(serviceTableRepository).findById(serviceTableId);
        verify(serviceTableRepository, never()).existsByNumber(anyInt());
        verify(serviceTableRepository, never()).save(any());
        verifyNoInteractions(serviceTableMapper);
    }

    @Test
    void shouldNotUpdateServiceTableWhenAnotherTableAlreadyUsesNumber() {
        Long serviceTableId = 1L;
        ServiceTable serviceTable = ServiceTable.create(1, 4);

        UpdateServiceTableRequest request = new UpdateServiceTableRequest(2, 6);

        when(serviceTableRepository.findById(serviceTableId)).thenReturn(Optional.of(serviceTable));
        when(serviceTableRepository.existsByNumber(2)).thenReturn(true);

        assertThatThrownBy(() -> updateServiceTableUseCase.execute(serviceTableId, request))
                .isInstanceOf(BusinessException.class)
                .hasMessage("A service table with this number already exists.");

        verify(serviceTableRepository).findById(serviceTableId);
        verify(serviceTableRepository).existsByNumber(2);
        verify(serviceTableRepository, never()).save(any());
        verifyNoInteractions(serviceTableMapper);
    }
}