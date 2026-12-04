
package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.SalesDetails;
import com.luminar.repository.SalesDetailsRepository;

@Service
public class SalesDetailsServiceImpl implements SalesDetailsService {

    @Autowired
    private SalesDetailsRepository salesDetailsRepository;

    @Override
    public SalesDetails saveSale(SalesDetails sale) {
        return salesDetailsRepository.save(sale);
    }

    @Override
    public List<SalesDetails> getAllSales() {
        return salesDetailsRepository.findAll();
    }

    @Override
    public SalesDetails getSaleById(Integer id) {
        return salesDetailsRepository.findById(id).orElse(null);
    }

    @Override
    public SalesDetails updateSale(Integer id, SalesDetails sale) {

        SalesDetails existingSale =
                salesDetailsRepository.findById(id).orElse(null);

        if (existingSale != null) {
            existingSale.setCustomers(sale.getCustomers());
            existingSale.setBillNo(sale.getBillNo());
            existingSale.setSaleDate(sale.getSaleDate());
            existingSale.setSaleTotalAmount(sale.getSaleTotalAmount());

            return salesDetailsRepository.save(existingSale);
        }

        return null;
    }

    @Override
    public void deleteSale(Integer id) {
        salesDetailsRepository.deleteById(id);
    }
}
