package com.jsp.mainproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.mainproject.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

	boolean existsByNameAndCategory(String name, String category);

}
