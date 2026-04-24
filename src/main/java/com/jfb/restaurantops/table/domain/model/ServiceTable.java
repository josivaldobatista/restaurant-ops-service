package com.jfb.restaurantops.table.domain.model;

import com.jfb.restaurantops.common.exception.BusinessException;
import com.jfb.restaurantops.common.model.BaseEntity;
import com.jfb.restaurantops.table.domain.enums.ServiceTableStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "service_tables")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ServiceTable extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "table_number", nullable = false, unique = true)
    private Integer number;

    @Column(nullable = false)
    private Integer capacity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ServiceTableStatus status;

    private ServiceTable(Integer number, Integer capacity) {
        validateNumber(number);
        validateCapacity(capacity);

        this.number = number;
        this.capacity = capacity;
        this.status = ServiceTableStatus.AVAILABLE;
    }

    public static ServiceTable create(Integer number, Integer capacity) {
        return new ServiceTable(number, capacity);
    }

    public void update(Integer number, Integer capacity) {
        validateActive();
        validateNumber(number);
        validateCapacity(capacity);

        this.number = number;
        this.capacity = capacity;
    }

    public void updateStatus(ServiceTableStatus status) {
        if (status == null) {
            throw new BusinessException("Service table status is required.");
        }

        this.status = status;
    }

    private void validateActive() {
        if (this.status == ServiceTableStatus.INACTIVE) {
            throw new BusinessException("Inactive service table cannot be changed.");
        }
    }

    private void validateNumber(Integer number) {
        if (number == null || number <= 0) {
            throw new BusinessException("Service table number must be greater than zero.");
        }
    }

    private void validateCapacity(Integer capacity) {
        if (capacity == null || capacity <= 0) {
            throw new BusinessException("Service table capacity must be greater than zero.");
        }
    }
}