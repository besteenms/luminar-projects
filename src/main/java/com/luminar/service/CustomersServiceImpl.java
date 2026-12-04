
package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Customers;
import com.luminar.repository.CustomersRepository;

@Service
public class CustomersServiceImpl implements CustomersService {

    @Autowired
    private CustomersRepository customersRepository;

    @Override
    public Customers saveCustomer(Customers customer) {
        return customersRepository.save(customer);
    }

    @Override
    public List<Customers> getAllCustomers() {
        return customersRepository.findAll();
    }

    @Override
    public Customers getCustomerById(Integer id) {
        return customersRepository.findById(id).orElse(null);
    }

    @Override
    public Customers updateCustomer(Integer id, Customers customer) {

        Customers existingCustomer = customersRepository.findById(id).orElse(null);

        if (existingCustomer != null) {
            existingCustomer.setCustomerName(customer.getCustomerName());
            existingCustomer.setCustomerAddress(customer.getCustomerAddress());
            existingCustomer.setCustomerPhone(customer.getCustomerPhone());

            return customersRepository.save(existingCustomer);
        }

        return null;
    }

    @Override
    public void deleteCustomer(Integer id) {
        customersRepository.deleteById(id);
    }
}
