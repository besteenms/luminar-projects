
package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.luminar.entity.SalesSubItemsDetails;
import com.luminar.service.SalesSubItemsDetailsService;
import com.luminar.service.SalesDetailsService;
import com.luminar.service.FlowersService;

@Controller
@RequestMapping("/sales-sub-items-details")
public class SalesSubItemsDetailsController {

	@Autowired
	private SalesSubItemsDetailsService salesSubItemsDetailsService;

	@Autowired
	private SalesDetailsService salesDetailsService;

	@Autowired
	private FlowersService flowersService;

	@GetMapping("/list")
	public String getAllSalesSubItems(Model model) {

		model.addAttribute("salesSubItems", salesSubItemsDetailsService.getAllSalesSubItems());

		return "sales-sub-items";
	}

	@GetMapping("/add")
	public String addSalesSubItemForm(Model model) {

		model.addAttribute("salesSubItem", new SalesSubItemsDetails());

		model.addAttribute("sales", salesDetailsService.getAllSales());

		model.addAttribute("flowers", flowersService.getAllFlowers());

		return "sales-sub-items";
	}

	@PostMapping("/save")
	public String saveSalesSubItem(@ModelAttribute SalesSubItemsDetails salesSubItem) {

		salesSubItemsDetailsService.saveSalesSubItem(salesSubItem);

		return "redirect:/sales-sub-items-details/list";
	}

	@GetMapping("/edit/{id}")
	public String editSalesSubItem(@PathVariable Integer id, Model model) {

		model.addAttribute("salesSubItem", salesSubItemsDetailsService.getSalesSubItemById(id));

		model.addAttribute("sales", salesDetailsService.getAllSales());

		model.addAttribute("flowers", flowersService.getAllFlowers());

		return "sales-sub-items";
	}

	@PostMapping("/update/{id}")
	public String updateSalesSubItem(@PathVariable Integer id, @ModelAttribute SalesSubItemsDetails salesSubItem) {

		salesSubItemsDetailsService.updateSalesSubItem(id, salesSubItem);

		return "redirect:/sales-sub-items-details/list";
	}

	@GetMapping("/delete/{id}")
	public String deleteSalesSubItem(@PathVariable Integer id) {

		salesSubItemsDetailsService.deleteSalesSubItem(id);

		return "redirect:/sales-sub-items-details/list";
	}
}
