package com.organicsattva.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.organicsattva.entity.Customer;




public interface CustomerRepository extends JpaRepository<Customer,Long> {
}