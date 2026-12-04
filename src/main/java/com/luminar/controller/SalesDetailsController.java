
package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.luminar.entity.SalesDetails;
import com.luminar.service.SalesDetailsService;
import com.luminar.service.CustomersService;

@Controller
@RequestMapping("/sales-details")
public class SalesDetailsController {

    @Autowired
    private SalesDetailsService salesDetailsService;

    @Autowired
    private CustomersService customersService;

    @GetMapping("/list")
    public String getAllSales(Model model) {

        model.addAttribute("sales", salesDetailsService.getAllSales());

        return "sales";
    }

    @GetMapping("/add")
    public String addSaleForm(Model model) {

        model.addAttribute("sale", new SalesDetails());
        model.addAttribute("customers", customersService.getAllCustomers());

        return "sales";
    }

    @PostMapping("/save")
    public String saveSale(@ModelAttribute SalesDetails sale) {

        salesDetailsService.saveSale(sale);

        return "redirect:/sales-details/list";
    }

    @GetMapping("/edit/{id}")
    public String editSale(@PathVariable Integer id, Model model) {

        model.addAttribute("sale", salesDetailsService.getSaleById(id));
        model.addAttribute("customers", customersService.getAllCustomers());

        return "sales";
    }

    @PostMapping("/update/{id}")
    public String updateSale(
            @PathVariable Integer id,
            @ModelAttribute SalesDetails sale) {

        salesDetailsService.updateSale(id, sale);

        return "redirect:/sales-details/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteSale(@PathVariable Integer id) {

        salesDetailsService.deleteSale(id);

        return "redirect:/sales-details/list";
    }
}
