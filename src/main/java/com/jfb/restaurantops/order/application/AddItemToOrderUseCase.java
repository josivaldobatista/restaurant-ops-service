package com.jfb.restaurantops.order.application;

import com.jfb.restaurantops.auth.application.AuthenticatedUserService;
import com.jfb.restaurantops.common.exception.ResourceNotFoundException;
import com.jfb.restaurantops.order.api.request.AddItemToOrderRequest;
import com.jfb.restaurantops.order.api.response.OrderResponse;
import com.jfb.restaurantops.order.domain.model.Order;
import com.jfb.restaurantops.order.domain.repository.OrderRepository;
import com.jfb.restaurantops.order.mapper.OrderMapper;
import com.jfb.restaurantops.product.domain.model.Product;
import com.jfb.restaurantops.product.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AddItemToOrderUseCase {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;
    private final AuthenticatedUserService authenticatedUserService;

    @Transactional
    public OrderResponse execute(Long orderId, AddItemToOrderRequest request) {
        Long companyId = authenticatedUserService.getCompanyId();

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found."));

        Product product = productRepository.findByIdAndCompanyId(request.productId(), companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found."));

        order.addItem(
                product.getId(),
                product.getName(),
                product.getPrice(),
                request.quantity()
        );

        Order savedOrder = orderRepository.save(order);

        return orderMapper.toResponse(savedOrder);
    }
}