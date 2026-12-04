package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.FlowerStockDetails;

public interface FlowerStockDetailsRepository extends JpaRepository<FlowerStockDetails, Integer> {
	/*
	 * @Query("SELECT s FROM FlowerStockDetails s WHERE s.flowers = :flower AND s.stock > 0 ORDER BY s.stockDate ASC, s.stockId ASC"
	 * ) List<FlowerStockDetails> findAvailableStock(@Param("flower") Flowers
	 * flower);
	 */
}
