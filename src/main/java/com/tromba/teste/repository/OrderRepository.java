package com.tromba.teste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tromba.teste.entities.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
