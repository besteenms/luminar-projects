
package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.luminar.entity.RateHistoryDetails;
import com.luminar.service.RateHistoryDetailsService;
import com.luminar.service.FlowersService;

@Controller
@RequestMapping("/rate-history-details")
public class RateHistoryDetailsController {

    @Autowired
    private RateHistoryDetailsService rateHistoryDetailsService;

    @Autowired
    private FlowersService flowersService;

    @GetMapping("/list")
    public String getAllRateHistory(Model model) {

        model.addAttribute("rateHistoryList",
                rateHistoryDetailsService.getAllRateHistory());

        return "rate-history";
    }

    @GetMapping("/add")
    public String addRateHistoryForm(Model model) {

        model.addAttribute("rateHistory", new RateHistoryDetails());
        model.addAttribute("flowers", flowersService.getAllFlowers());

        return "rate-history";
    }

    @PostMapping("/save")
    public String saveRateHistory(
            @ModelAttribute RateHistoryDetails rateHistory) {

        rateHistoryDetailsService.saveRateHistory(rateHistory);

        return "redirect:/rate-history-details/list";
    }

    @GetMapping("/edit/{id}")
    public String editRateHistory(
            @PathVariable Integer id, Model model) {

        model.addAttribute("rateHistory",
                rateHistoryDetailsService.getRateHistoryById(id));

        model.addAttribute("flowers", flowersService.getAllFlowers());

        return "rate-history";
    }

    @PostMapping("/update/{id}")
    public String updateRateHistory(
            @PathVariable Integer id,
            @ModelAttribute RateHistoryDetails rateHistory) {

        rateHistoryDetailsService.updateRateHistory(id, rateHistory);

        return "redirect:/rate-history-details/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteRateHistory(@PathVariable Integer id) {

        rateHistoryDetailsService.deleteRateHistory(id);

        return "redirect:/rate-history-details/list";
    }
}
