
package com.luminar.service;

import java.util.List;

import com.luminar.entity.RateHistoryDetails;

public interface RateHistoryDetailsService {

    RateHistoryDetails saveRateHistory(RateHistoryDetails rateHistory);

    List<RateHistoryDetails> getAllRateHistory();

    RateHistoryDetails getRateHistoryById(Integer id);

    RateHistoryDetails updateRateHistory(Integer id, RateHistoryDetails rateHistory);

    void deleteRateHistory(Integer id);
}
