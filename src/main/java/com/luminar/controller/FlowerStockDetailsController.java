
package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.luminar.entity.FlowerStockDetails;
import com.luminar.service.FlowerStockDetailsService;
import com.luminar.service.FlowersService;

@Controller
@RequestMapping("/flower-stock-details")
public class FlowerStockDetailsController {

	@Autowired
	private FlowerStockDetailsService flowerStockDetailsService;

	@Autowired
	private FlowersService flowersService;

	@GetMapping("/list")
	public String getAllFlowerStocks(Model model) {

		model.addAttribute("stocks", flowerStockDetailsService.getAllFlowerStocks());

		return "flower-stock";
	}

	@GetMapping("/add")
	public String addFlowerStockForm(Model model) {

		model.addAttribute("stock", new FlowerStockDetails());

		model.addAttribute("flowers", flowersService.getAllFlowers());

		return "flower-stock";
	}

	@PostMapping("/save")
	public String saveFlowerStock(@ModelAttribute FlowerStockDetails stock) {

		flowerStockDetailsService.saveFlowerStock(stock);

		return "redirect:/flower-stock-details/list";
	}

	@GetMapping("/edit/{id}")
	public String editFlowerStock(@PathVariable Integer id, Model model) {

		model.addAttribute("stock", flowerStockDetailsService.getFlowerStockById(id));

		model.addAttribute("flowers", flowersService.getAllFlowers());

		return "flower-stock";
	}

	@PostMapping("/update/{id}")
	public String updateFlowerStock(@PathVariable Integer id, @ModelAttribute FlowerStockDetails stock) {

		flowerStockDetailsService.updateFlowerStock(id, stock);

		return "redirect:/flower-stock-details/list";
	}

	@GetMapping("/delete/{id}")
	public String deleteFlowerStock(@PathVariable Integer id) {

		flowerStockDetailsService.deleteFlowerStock(id);

		return "redirect:/flower-stock-details/list";
	}
}
