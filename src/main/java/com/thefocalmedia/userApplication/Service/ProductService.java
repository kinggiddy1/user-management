package com.thefocalmedia.userApplication.Service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.thefocalmedia.userApplication.Dto.ProductRequest;
import com.thefocalmedia.userApplication.Model.Product;
import com.thefocalmedia.userApplication.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository products;

    public List<Product> list() {
        return products.findAll();
    }

    public Product get(Long id) {
        return products.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }

    public Product create(ProductRequest request) {
        return save(new Product(), request);
    }

    public Product update(Long id, ProductRequest request) {
        return save(get(id), request);
    }

    public void delete(Long id) {
        products.delete(get(id));
    }

    private Product save(Product product, ProductRequest request) {
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        return products.save(product);
    }
}

