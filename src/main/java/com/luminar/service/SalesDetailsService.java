
package com.luminar.service;

import java.util.List;

import com.luminar.entity.SalesDetails;

public interface SalesDetailsService {

    SalesDetails saveSale(SalesDetails sale);

    List<SalesDetails> getAllSales();

    SalesDetails getSaleById(Integer id);

    SalesDetails updateSale(Integer id, SalesDetails sale);

    void deleteSale(Integer id);
}
