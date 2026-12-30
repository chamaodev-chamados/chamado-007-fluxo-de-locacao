package com.rotalivre.locacao.repository;

import com.rotalivre.locacao.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
