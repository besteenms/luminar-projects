
package com.luminar.service;

import java.util.List;

import com.luminar.entity.SalesSubItemsDetails;

public interface SalesSubItemsDetailsService {

    SalesSubItemsDetails saveSalesSubItem(SalesSubItemsDetails salesSubItem);

    List<SalesSubItemsDetails> getAllSalesSubItems();

    SalesSubItemsDetails getSalesSubItemById(Integer id);

    SalesSubItemsDetails updateSalesSubItem(Integer id, SalesSubItemsDetails salesSubItem);

    void deleteSalesSubItem(Integer id);
}
