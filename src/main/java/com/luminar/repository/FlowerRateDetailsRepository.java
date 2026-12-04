package com.luminar.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.FlowerRateDetails;

public interface FlowerRateDetailsRepository extends JpaRepository<FlowerRateDetails, Integer>{
	//List<FlowerRateDetails> findByFlowers_FlowerIdOrderByDateFlowerRateDesc(Integer flowerId );


}
