package com.tromba.teste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tromba.teste.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
