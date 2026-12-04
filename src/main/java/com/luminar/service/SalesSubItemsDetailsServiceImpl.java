
package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.SalesSubItemsDetails;
import com.luminar.repository.SalesSubItemsDetailsRepository;

@Service
public class SalesSubItemsDetailsServiceImpl implements SalesSubItemsDetailsService {

    @Autowired
    private SalesSubItemsDetailsRepository salesSubItemsDetailsRepository;

    @Override
    public SalesSubItemsDetails saveSalesSubItem(SalesSubItemsDetails salesSubItem) {
        return salesSubItemsDetailsRepository.save(salesSubItem);
    }

    @Override
    public List<SalesSubItemsDetails> getAllSalesSubItems() {
        return salesSubItemsDetailsRepository.findAll();
    }

    @Override
    public SalesSubItemsDetails getSalesSubItemById(Integer id) {
        return salesSubItemsDetailsRepository.findById(id).orElse(null);
    }

    @Override
    public SalesSubItemsDetails updateSalesSubItem(Integer id, SalesSubItemsDetails salesSubItem) {

        SalesSubItemsDetails existingItem =
                salesSubItemsDetailsRepository.findById(id).orElse(null);

        if (existingItem != null) {
            existingItem.setSalesDetails(salesSubItem.getSalesDetails());
            existingItem.setFlowers(salesSubItem.getFlowers());
            existingItem.setQuantity(salesSubItem.getQuantity());
            existingItem.setRate(salesSubItem.getRate());

            return salesSubItemsDetailsRepository.save(existingItem);
        }

        return null;
    }

    @Override
    public void deleteSalesSubItem(Integer id) {
        salesSubItemsDetailsRepository.deleteById(id);
    }
}
