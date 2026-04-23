package com.jfb.restaurantops.product.api;

import com.jfb.restaurantops.product.api.request.CreateProductRequest;
import com.jfb.restaurantops.product.api.request.UpdateProductRequest;
import com.jfb.restaurantops.product.api.response.ProductResponse;
import com.jfb.restaurantops.product.application.CreateProductUseCase;
import com.jfb.restaurantops.product.application.DeactivateProductUseCase;
import com.jfb.restaurantops.product.application.GetProductByIdUseCase;
import com.jfb.restaurantops.product.application.ListProductsUseCase;
import com.jfb.restaurantops.product.application.UpdateProductUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final CreateProductUseCase createProductUseCase;
    private final GetProductByIdUseCase getProductByIdUseCase;
    private final ListProductsUseCase listProductsUseCase;
    private final UpdateProductUseCase updateProductUseCase;
    private final DeactivateProductUseCase deactivateProductUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody CreateProductRequest request) {
        return createProductUseCase.execute(request);
    }

    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable Long id) {
        return getProductByIdUseCase.execute(id);
    }

    @GetMapping
    public List<ProductResponse> list() {
        return listProductsUseCase.execute();
    }

    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Long id, @Valid @RequestBody UpdateProductRequest request) {
        return updateProductUseCase.execute(id, request);
    }

    @PatchMapping("/{id}/deactivate")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivate(@PathVariable Long id) {
        deactivateProductUseCase.execute(id);
    }
}