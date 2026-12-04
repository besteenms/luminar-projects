
package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.luminar.entity.Customers;
import com.luminar.service.CustomersService;

@Controller
@RequestMapping("/customer-details")
public class CustomersController {

	@Autowired
	private CustomersService customersService;

	// Display all customers
	@GetMapping("/list")
	public String getAllCustomers(Model model) {

		model.addAttribute("customers", customersService.getAllCustomers());

		return "customers";
	}

	// Display add customer form
	@GetMapping("/add")
	public String addCustomerForm(Model model) {

		model.addAttribute("customers", customersService.getAllCustomers());

		model.addAttribute("customer", new Customers());

		return "customers";
	}

	// Save customer
	@PostMapping("/save")
	public String saveCustomer(@ModelAttribute Customers customer) {

		customersService.saveCustomer(customer);

		return "redirect:/customer-details/list";
	}

	// Display edit customer form
	@GetMapping("/edit/{id}")
	public String editCustomer(@PathVariable Integer id, Model model) {

		model.addAttribute("customers", customersService.getAllCustomers());

		model.addAttribute("customer", customersService.getCustomerById(id));

		return "customers";
	}

	// Update customer
	@PostMapping("/update/{id}")
	public String updateCustomer(@PathVariable Integer id, @ModelAttribute Customers customer) {

		customersService.updateCustomer(id, customer);

		return "redirect:/customer-details/list";
	}

	// Delete customer
	@GetMapping("/delete/{id}")
	public String deleteCustomer(@PathVariable Integer id) {

		customersService.deleteCustomer(id);

		return "redirect:/customer-details/list";
	}
}
