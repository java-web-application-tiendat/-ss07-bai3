package com.st.bai1.session07.bai3.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/menu")
public class MenuController {

    // Method-level @ModelAttribute: dùng chung cho mọi request trong Controller này
    @ModelAttribute("categories")
    public List<String> populateCategories() {
        return List.of("Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        // load dish từ DB
        Dish dish = dishService.findById(id);
        model.addAttribute("dish", dish);
        return "dish-edit";
    }

    @GetMapping("/search")
    public String showSearchForm(Model model) {
        model.addAttribute("searchForm", new DishSearchForm());
        return "dish-search";
    }
}