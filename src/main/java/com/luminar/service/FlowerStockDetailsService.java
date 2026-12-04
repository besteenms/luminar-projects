
package com.luminar.service;

import java.util.List;

import com.luminar.entity.FlowerStockDetails;

public interface FlowerStockDetailsService {

    FlowerStockDetails saveFlowerStock(FlowerStockDetails stock);

    List<FlowerStockDetails> getAllFlowerStocks();

    FlowerStockDetails getFlowerStockById(Integer id);

    FlowerStockDetails updateFlowerStock(Integer id, FlowerStockDetails stock);

    void deleteFlowerStock(Integer id);
}
