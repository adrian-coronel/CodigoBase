package com.splitcart.product.mapper;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public com.splitcart.product.model.Product toDomain(
            com.splitcart.product.api.model.Product source) {
        if (source == null) {
            return null;
        }
        com.splitcart.product.model.Product target = new com.splitcart.product.model.Product();
        target.setId(source.getId());
        target.setName(source.getName());
        target.setCategory(source.getCategory());
        target.setPrice(source.getPrice() != null ? source.getPrice().doubleValue() : null);
        return target;
    }

    public com.splitcart.product.api.model.Product toApi(
            com.splitcart.product.model.Product source) {
        if (source == null) {
            return null;
        }
        return new com.splitcart.product.api.model.Product()
                .id(source.getId())
                .name(source.getName())
                .category(source.getCategory())
                .price(source.getPrice() != null ? BigDecimal.valueOf(source.getPrice()) : null);
    }
}