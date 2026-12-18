
package com.splitcart.product.repo;

import com.splitcart.product.model.Product;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

/*
Completar el repository que consuma de mongoDb de manera reactiva los productos
 */
public interface ProductRepository extends ReactiveMongoRepository<Product, String> {

}
