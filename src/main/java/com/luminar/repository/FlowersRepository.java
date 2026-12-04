package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.Flowers;

public interface FlowersRepository extends JpaRepository<Flowers, Integer>{

}
