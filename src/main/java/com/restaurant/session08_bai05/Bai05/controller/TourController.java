package com.restaurant.session08_bai05.Bai05.controller;

import com.restaurant.session08_bai05.Bai05.dto.TourDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/tours")
public class TourController {

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        if (!model.containsAttribute("tourDto")) {
            model.addAttribute("tourDto", new TourDto());
        }
        return "create-tour";
    }

    @PostMapping("/create")
    public String createTour(@Valid @ModelAttribute("tourDto") TourDto tourDto,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            return "create-tour";
        }

        model.addAttribute("successMessage", "Tao tour thanh cong: " + tourDto.getTourCode());
        model.addAttribute("tourDto", new TourDto());
        return "create-tour";
    }
}


