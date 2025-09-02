package com.example.demoThymeLeafJPA.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.domain.Sort;

import com.example.demoThymeLeafJPA.entity.Product;
import com.example.demoThymeLeafJPA.repository.ProductRepository;

@Controller
public class ProductsController {
    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/products")
    public String listProducts(Model model) {
        return "products";
    }

    @GetMapping("/products/data")
    public String listProductsData(
        Model model,
        @RequestParam int draw,
        @RequestParam int start,
        @RequestParam int length,
        @RequestParam("search[value]") String searchTerm
    ) {
        Page<Product> productPage = productRepository.findByNameContainingIgnoreCase(
            searchTerm,
            PageRequest.of(start / length, length, Sort.by("name").ascending())
        );
        model.addAttribute("draw", draw);
        model.addAttribute("recordsTotal", productPage.getTotalElements());
        model.addAttribute("recordsFiltered", productPage.getTotalElements());
        model.addAttribute("data", productPage.getContent());
        return "products::table"; // Assuming you have a Thymeleaf fragment named "table" in your "products.html" template.
    }
}