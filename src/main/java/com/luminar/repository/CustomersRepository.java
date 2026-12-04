package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.Customers;

public interface CustomersRepository extends JpaRepository<Customers, Integer>{

}
