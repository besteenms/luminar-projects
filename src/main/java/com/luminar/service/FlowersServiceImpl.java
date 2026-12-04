
package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Flowers;
import com.luminar.repository.FlowersRepository;

@Service
public class FlowersServiceImpl implements FlowersService {

	@Autowired
	private FlowersRepository flowersRepository;

	@Override
	public Flowers saveFlower(Flowers flower) {
		return flowersRepository.save(flower);
	}

	@Override
	public List<Flowers> getAllFlowers() {
		return flowersRepository.findAll();
	}

	@Override
	public Flowers getFlowerById(Integer id) {
		return flowersRepository.findById(id).orElse(null);
	}

	@Override
	public Flowers updateFlower(Integer id, Flowers flower) {

		Flowers existingFlower = flowersRepository.findById(id).orElse(null);

		if (existingFlower != null) {
			existingFlower.setFlowerName(flower.getFlowerName());

			return flowersRepository.save(existingFlower);
		}

		return null;
	}

	@Override
	public void deleteFlower(Integer id) {
		flowersRepository.deleteById(id);
	}
}
