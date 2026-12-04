package com.luminar.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.SalesSubItemsDetails;

public interface SalesSubItemsDetailsRepository extends JpaRepository<SalesSubItemsDetails, Integer>{
	//List<SalesSubItemsDetails> findBySalesDetails_SaleId(Integer saleId);

}
