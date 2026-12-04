
package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.luminar.entity.Flowers;
import com.luminar.service.FlowersService;

@Controller
@RequestMapping("/flower-details")
public class FlowersController {

    @Autowired
    private FlowersService flowersService;

    // Display all flowers
    @GetMapping("/list")
    public String getAllFlowers(Model model) {

        model.addAttribute("flowers",
                flowersService.getAllFlowers());

        return "flowers";
    }

    // Display add flower form
    @GetMapping("/add")
    public String addFlowerForm(Model model) {

        model.addAttribute("flowers",
                flowersService.getAllFlowers());

        model.addAttribute("flower", new Flowers());

        return "flowers";
    }

    // Save flower
    @PostMapping("/save")
    public String saveFlower(@ModelAttribute Flowers flower) {

        flowersService.saveFlower(flower);

        return "redirect:/flower-details/list";
    }

    // Display edit flower form
    @GetMapping("/edit/{id}")
    public String editFlower(
            @PathVariable Integer id, Model model) {

        model.addAttribute("flowers",
                flowersService.getAllFlowers());

        model.addAttribute("flower",
                flowersService.getFlowerById(id));

        return "flowers";
    }

    // Update flower
    @PostMapping("/update/{id}")
    public String updateFlower(
            @PathVariable Integer id,
            @ModelAttribute Flowers flower) {

        flowersService.updateFlower(id, flower);

        return "redirect:/flower-details/list";
    }

    // Delete flower
    @GetMapping("/delete/{id}")
    public String deleteFlower(@PathVariable Integer id) {

        flowersService.deleteFlower(id);

        return "redirect:/flower-details/list";
    }
}
