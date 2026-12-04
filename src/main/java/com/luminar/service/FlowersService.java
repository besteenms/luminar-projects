
package com.luminar.service;

import java.util.List;

import com.luminar.entity.Flowers;

public interface FlowersService {

    Flowers saveFlower(Flowers flower);

    List<Flowers> getAllFlowers();

    Flowers getFlowerById(Integer id);

    Flowers updateFlower(Integer id, Flowers flower);

    void deleteFlower(Integer id);
}
