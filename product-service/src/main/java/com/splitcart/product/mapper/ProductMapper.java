package com.splitcart.product.mapper;

import com.splitcart.product.model.Product;
import org.mapstruct.Mapper;
import reactor.core.publisher.Mono;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    com.splitcart.product.model.Product toDomain(
            com.splitcart.product.api.model.Product source
    );

    com.splitcart.product.api.model.Product toApi(
            com.splitcart.product.model.Product source
    );
}

