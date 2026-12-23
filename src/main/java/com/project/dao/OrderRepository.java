package com.project.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
