
package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.luminar.entity.PaymentDetails;
import com.luminar.service.PaymentDetailsService;
import com.luminar.service.SalesDetailsService;

@Controller
@RequestMapping("/payment-details")
public class PaymentDetailsController {

	@Autowired
	private PaymentDetailsService paymentDetailsService;

	@Autowired
	private SalesDetailsService salesDetailsService;

	@GetMapping("/list")
	public String getAllPayments(Model model) {

		model.addAttribute("payments", paymentDetailsService.getAllPayments());

		return "payments";
	}

	@GetMapping("/add")
	public String addPaymentForm(Model model) {

		model.addAttribute("payment", new PaymentDetails());

		model.addAttribute("sales", salesDetailsService.getAllSales());

		return "payments";
	}

	@PostMapping("/save")
	public String savePayment(@ModelAttribute PaymentDetails payment) {

		paymentDetailsService.savePayment(payment);

		return "redirect:/payment-details/list";
	}

	@GetMapping("/edit/{id}")
	public String editPayment(@PathVariable Integer id, Model model) {

		model.addAttribute("payment", paymentDetailsService.getPaymentById(id));

		model.addAttribute("sales", salesDetailsService.getAllSales());

		return "payments";
	}

	@PostMapping("/update/{id}")
	public String updatePayment(@PathVariable Integer id, @ModelAttribute PaymentDetails payment) {

		paymentDetailsService.updatePayment(id, payment);

		return "redirect:/payment-details/list";
	}

	@GetMapping("/delete/{id}")
	public String deletePayment(@PathVariable Integer id) {

		paymentDetailsService.deletePayment(id);

		return "redirect:/payment-details/list";
	}
}
