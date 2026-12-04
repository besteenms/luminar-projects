
package com.luminar.service;

import java.util.List;

import com.luminar.entity.FlowerRateDetails;

public interface FlowerRateDetailsService {

    FlowerRateDetails saveFlowerRate(FlowerRateDetails flowerRate);

    List<FlowerRateDetails> getAllFlowerRates();

    FlowerRateDetails getFlowerRateById(Integer id);

    FlowerRateDetails updateFlowerRate(Integer id, FlowerRateDetails flowerRate);

    void deleteFlowerRate(Integer id);
}
