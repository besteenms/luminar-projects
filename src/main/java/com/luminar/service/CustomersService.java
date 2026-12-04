
package com.luminar.service;

import java.util.List;

import com.luminar.entity.Customers;

public interface CustomersService {

    Customers saveCustomer(Customers customer);

    List<Customers> getAllCustomers();

    Customers getCustomerById(Integer id);

    Customers updateCustomer(Integer id, Customers customer);

    void deleteCustomer(Integer id);
}
