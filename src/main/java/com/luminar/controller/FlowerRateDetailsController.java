
package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.luminar.entity.FlowerRateDetails;
import com.luminar.service.FlowerRateDetailsService;
import com.luminar.service.FlowersService;

@Controller
@RequestMapping("/flower-rate-details")
public class FlowerRateDetailsController {

    @Autowired
    private FlowerRateDetailsService flowerRateDetailsService;

    @Autowired
    private FlowersService flowersService;

    @GetMapping("/list")
    public String getAllFlowerRates(Model model) {
        model.addAttribute("flowerRates",
                flowerRateDetailsService.getAllFlowerRates());
        return "flower-rates";
    }

    @GetMapping("/add")
    public String addFlowerRateForm(Model model) {
        model.addAttribute("flowerRate", new FlowerRateDetails());
        model.addAttribute("flowers", flowersService.getAllFlowers());
        return "flower-rates";
    }

    @PostMapping("/save")
    public String saveFlowerRate(
            @ModelAttribute FlowerRateDetails flowerRate) {
        flowerRateDetailsService.saveFlowerRate(flowerRate);
        return "redirect:/flower-rate-details/list";
    }

    @GetMapping("/edit/{id}")
    public String editFlowerRate(
            @PathVariable Integer id, Model model) {
        model.addAttribute("flowerRate",
                flowerRateDetailsService.getFlowerRateById(id));
        model.addAttribute("flowers", flowersService.getAllFlowers());
        return "flower-rates";
    }

    @PostMapping("/update/{id}")
    public String updateFlowerRate(
            @PathVariable Integer id,
            @ModelAttribute FlowerRateDetails flowerRate) {
        flowerRateDetailsService.updateFlowerRate(id, flowerRate);
        return "redirect:/flower-rate-details/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteFlowerRate(@PathVariable Integer id) {
        flowerRateDetailsService.deleteFlowerRate(id);
        return "redirect:/flower-rate-details/list";
    }
}
