package com.it210java_web_session07_bai02.controller;

import com.it210java_web_session07_bai02.Model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/dish")
public class DishController {

    @ModelAttribute("categories")
    public List<String> getCategories() {
        return Arrays.asList(
                "Món chính",
                "Đồ uống",
                "Tráng miệng",
                "Topping"
        );
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish/add";
    }

    @PostMapping("/add")
    public String addDish(@ModelAttribute Dish dish, Model model) {
        System.out.println("ADD: " + dish.getName() + " - " + dish.getCategory());
        model.addAttribute("message", "Thêm thành công!");
        model.addAttribute("dish", new Dish());
        return "dish/add";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Dish dish = new Dish(id, "Phở bò", "Món chính");
        model.addAttribute("dish", dish);
        return "dish/edit";
    }

    @PostMapping("/edit")
    public String updateDish(@ModelAttribute Dish dish, Model model) {
        System.out.println("EDIT: " + dish.getName() + " - " + dish.getCategory());
        model.addAttribute("message", "Cập nhật thành công!");
        model.addAttribute("dish", dish);
        return "dish/edit";
    }

    @GetMapping("/search")
    public String showSearchForm() {
        return "dish/search";
    }
}