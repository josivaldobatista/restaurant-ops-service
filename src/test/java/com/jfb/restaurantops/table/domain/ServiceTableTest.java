package com.jfb.restaurantops.table.domain;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.table.domain.enums.ServiceTableStatus;
import com.jfb.restaurantops.table.domain.model.ServiceTable;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ServiceTableTest {

    @Test
    void shouldCreateAvailableServiceTable() {
        ServiceTable serviceTable = ServiceTable.create(1, 4);

        assertThat(serviceTable.getNumber()).isEqualTo(1);
        assertThat(serviceTable.getCapacity()).isEqualTo(4);
        assertThat(serviceTable.getStatus()).isEqualTo(ServiceTableStatus.AVAILABLE);
    }

    @Test
    void shouldNotCreateServiceTableWithNullNumber() {
        assertThatThrownBy(() -> ServiceTable.create(null, 4))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Service table number must be greater than zero.");
    }

    @Test
    void shouldNotCreateServiceTableWithZeroNumber() {
        assertThatThrownBy(() -> ServiceTable.create(0, 4))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Service table number must be greater than zero.");
    }

    @Test
    void shouldNotCreateServiceTableWithNullCapacity() {
        assertThatThrownBy(() -> ServiceTable.create(1, null))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Service table capacity must be greater than zero.");
    }

    @Test
    void shouldNotCreateServiceTableWithZeroCapacity() {
        assertThatThrownBy(() -> ServiceTable.create(1, 0))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Service table capacity must be greater than zero.");
    }

    @Test
    void shouldUpdateServiceTable() {
        ServiceTable serviceTable = ServiceTable.create(1, 4);

        serviceTable.update(2, 6);

        assertThat(serviceTable.getNumber()).isEqualTo(2);
        assertThat(serviceTable.getCapacity()).isEqualTo(6);
    }

    @Test
    void shouldUpdateStatus() {
        ServiceTable serviceTable = ServiceTable.create(1, 4);

        serviceTable.updateStatus(ServiceTableStatus.OCCUPIED);

        assertThat(serviceTable.getStatus()).isEqualTo(ServiceTableStatus.OCCUPIED);
    }

    @Test
    void shouldNotUpdateStatusWithNullStatus() {
        ServiceTable serviceTable = ServiceTable.create(1, 4);

        assertThatThrownBy(() -> serviceTable.updateStatus(null))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Service table status is required.");
    }

    @Test
    void shouldNotUpdateInactiveServiceTable() {
        ServiceTable serviceTable = ServiceTable.create(1, 4);
        serviceTable.updateStatus(ServiceTableStatus.INACTIVE);

        assertThatThrownBy(() -> serviceTable.update(2, 6))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Inactive service table cannot be changed.");
    }
}