package com.thefocalmedia.userApplication.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.thefocalmedia.userApplication.Model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
