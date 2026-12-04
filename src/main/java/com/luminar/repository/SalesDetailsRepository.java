package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.SalesDetails;

public interface SalesDetailsRepository extends JpaRepository<SalesDetails, Integer>{
	/*
	 * @Query("SELECT COALESCE(MAX(s.billNo), 1000) + 1 FROM SalesDetails s")
	 * Integer getNextBillNo();
	 */

}
