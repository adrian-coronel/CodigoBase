
package com.splitcart.product.service;

import com.splitcart.product.api.model.Availability;
import com.splitcart.product.api.model.Product;
import com.splitcart.product.mapper.ProductMapper;
import com.splitcart.product.repo.ProductRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/*
    implementar los metodos list, getById y availability usando el repositorio ProductRepository
 */
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private static final int AVAILABLE_STOCK = 10;
    private static final int NO_STOCK = 0;

    private final ProductRepository repository;
    private final ProductMapper productMapper;

    @Override
    public Flux<Product> list(String category, BigDecimal maxPrice, int page, int size) {
        int safePage = Math.max(page, 0);
        int safeSize = Math.max(size, 1);

        Flux<com.splitcart.product.model.Product> source = repository.findAll();

        if (category != null && !category.isBlank()) {
            String normalizedCategory = category.trim();
            source = source.filter(p -> normalizedCategory.equalsIgnoreCase(p.getCategory()));
        }

        if (maxPrice != null) {
            double max = maxPrice.doubleValue();
            source = source.filter(p -> p.getPrice() != null && p.getPrice() <= max);
        }

        return source
                .skip((long) safePage * safeSize)
                .take(safeSize)
                .map(this::toApiProduct);
    }

    @Override
    public Mono<Product> getById(String id) {
        return  repository.findById(id).map(productMapper::toApi);
    }

    @Override
    public Flux<Availability> availability(List<String> skus) {
        return repository.findAllById(skus)
                .map(com.splitcart.product.model.Product::getId)
                .collect(Collectors.toSet())
                .flatMapMany(
                        existing ->
                            Flux.fromIterable(skus)
                                    .distinct()
                                    .map(sku -> toAvailability(sku, existing)));
    }

    private Availability toAvailability(String sku, Set<String> existing) {
        return new Availability().sku(sku).available(existing.contains(sku) ? AVAILABLE_STOCK : NO_STOCK);
    }

    private Product toApiProduct(com.splitcart.product.model.Product doc) {
        Product dto = new Product();
        dto.setId(doc.getId());
        dto.setName(doc.getName());
        dto.setCategory(doc.getCategory());
        dto.setPrice(BigDecimal.valueOf(doc.getPrice()));
        return dto;
    }
}
