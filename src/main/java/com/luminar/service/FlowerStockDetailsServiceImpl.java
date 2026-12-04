
package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.FlowerStockDetails;
import com.luminar.repository.FlowerStockDetailsRepository;

@Service
public class FlowerStockDetailsServiceImpl implements FlowerStockDetailsService {

    @Autowired
    private FlowerStockDetailsRepository flowerStockDetailsRepository;

    @Override
    public FlowerStockDetails saveFlowerStock(FlowerStockDetails stock) {
        return flowerStockDetailsRepository.save(stock);
    }

    @Override
    public List<FlowerStockDetails> getAllFlowerStocks() {
        return flowerStockDetailsRepository.findAll();
    }

    @Override
    public FlowerStockDetails getFlowerStockById(Integer id) {
        return flowerStockDetailsRepository.findById(id).orElse(null);
    }

    @Override
    public FlowerStockDetails updateFlowerStock(Integer id, FlowerStockDetails stock) {

        FlowerStockDetails existingStock =
                flowerStockDetailsRepository.findById(id).orElse(null);

        if (existingStock != null) {
            existingStock.setFlowers(stock.getFlowers());
            existingStock.setStockDate(stock.getStockDate());
            existingStock.setStock(stock.getStock());

            return flowerStockDetailsRepository.save(existingStock);
        }

        return null;
    }

    @Override
    public void deleteFlowerStock(Integer id) {
        flowerStockDetailsRepository.deleteById(id);
    }
}
