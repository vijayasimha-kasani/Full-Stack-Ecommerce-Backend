package com.Store.Ecommerce.project.dao;

import com.Store.Ecommerce.project.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
