package com.jfb.restaurantops.order.api;

import com.jfb.restaurantops.order.api.request.AddItemToOrderRequest;
import com.jfb.restaurantops.order.api.request.CreateOrderRequest;
import com.jfb.restaurantops.order.api.response.OrderResponse;
import com.jfb.restaurantops.order.application.*;
import com.jfb.restaurantops.order.domain.enums.OrderStatus;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;
    private final AddItemToOrderUseCase addItemToOrderUseCase;
    private final GetOrderByIdUseCase getOrderByIdUseCase;
    private final SendOrderToPreparationUseCase sendOrderToPreparationUseCase;
    private final MarkOrderAsReadyUseCase markOrderAsReadyUseCase;
    private final FinishOrderUseCase finishOrderUseCase;
    private final CancelOrderUseCase cancelOrderUseCase;
    private final ListOrdersByStatusUseCase listOrdersByStatusUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse create(@Valid @RequestBody CreateOrderRequest request) {
        return createOrderUseCase.execute(request);
    }

    @GetMapping("/{id}")
    public OrderResponse getById(@PathVariable Long id) {
        return getOrderByIdUseCase.execute(id);
    }

    @PostMapping("/{id}/items")
    public OrderResponse addItem(
            @PathVariable Long id,
            @RequestParam Long companyId,
            @Valid @RequestBody AddItemToOrderRequest request
    ) {
        return addItemToOrderUseCase.execute(id, companyId, request);
    }

    @PatchMapping("/{id}/send-to-preparation")
    public OrderResponse sendToPreparation(@PathVariable Long id) {
        return sendOrderToPreparationUseCase.execute(id);
    }

    @PatchMapping("/{id}/ready")
    public OrderResponse markAsReady(@PathVariable Long id) {
        return markOrderAsReadyUseCase.execute(id);
    }

    @PatchMapping("/{id}/finish")
    public OrderResponse finish(@PathVariable Long id) {
        return finishOrderUseCase.execute(id);
    }

    @PatchMapping("/{id}/cancel")
    public OrderResponse cancel(@PathVariable Long id) {
        return cancelOrderUseCase.execute(id);
    }

    @GetMapping
    public List<OrderResponse> listByStatus(
            @RequestParam(required = false) OrderStatus status
    ) {
//        if (status == null) {
//            return listAll(); // opcional depois
//        }

        return listOrdersByStatusUseCase.execute(status);
    }
}