package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.FlowerRateDetails;
import com.luminar.repository.FlowerRateDetailsRepository;

@Service
public class FlowerRateDetailsServiceImpl implements FlowerRateDetailsService {

    @Autowired
    private FlowerRateDetailsRepository flowerRateDetailsRepository;

    @Override
    public FlowerRateDetails saveFlowerRate(FlowerRateDetails flowerRate) {
        return flowerRateDetailsRepository.save(flowerRate);
    }

    @Override
    public List<FlowerRateDetails> getAllFlowerRates() {
        return flowerRateDetailsRepository.findAll();
    }

    @Override
    public FlowerRateDetails getFlowerRateById(Integer id) {
        return flowerRateDetailsRepository.findById(id).orElse(null);
    }

    @Override
    public FlowerRateDetails updateFlowerRate(Integer id, FlowerRateDetails flowerRate) {

        FlowerRateDetails existingRate =
                flowerRateDetailsRepository.findById(id).orElse(null);

        if (existingRate != null) {
            existingRate.setFlowers(flowerRate.getFlowers());
            existingRate.setDateFlowerRate(flowerRate.getDateFlowerRate());
            existingRate.setFlowerRate(flowerRate.getFlowerRate());
            existingRate.setDateFlowerRate(flowerRate.getDateFlowerRate());

            return flowerRateDetailsRepository.save(existingRate);
        }

        return null;
    }

    @Override
    public void deleteFlowerRate(Integer id) {
        flowerRateDetailsRepository.deleteById(id);
    }
}
