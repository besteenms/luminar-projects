
package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.RateHistoryDetails;
import com.luminar.repository.RateHistoryDetailsRepository;

@Service
public class RateHistoryDetailsServiceImpl implements RateHistoryDetailsService {

    @Autowired
    private RateHistoryDetailsRepository rateHistoryDetailsRepository;

    @Override
    public RateHistoryDetails saveRateHistory(RateHistoryDetails rateHistory) {
        return rateHistoryDetailsRepository.save(rateHistory);
    }

    @Override
    public List<RateHistoryDetails> getAllRateHistory() {
        return rateHistoryDetailsRepository.findAll();
    }

    @Override
    public RateHistoryDetails getRateHistoryById(Integer id) {
        return rateHistoryDetailsRepository.findById(id).orElse(null);
    }

    @Override
    public RateHistoryDetails updateRateHistory(Integer id, RateHistoryDetails rateHistory) {

        RateHistoryDetails existingHistory =
                rateHistoryDetailsRepository.findById(id).orElse(null);

        if (existingHistory != null) {
            existingHistory.setFlowers(rateHistory.getFlowers());
            existingHistory.setChangedDate(rateHistory.getChangedDate());
            existingHistory.setNewRate(rateHistory.getNewRate());

            return rateHistoryDetailsRepository.save(existingHistory);
        }

        return null;
    }

    @Override
    public void deleteRateHistory(Integer id) {
        rateHistoryDetailsRepository.deleteById(id);
    }
}
