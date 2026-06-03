package com.example.ecommerce.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.ProductRepository;

@Controller
public class ProductController {

    @Autowired
    ProductRepository repo;

    List<Product> cart = new ArrayList<>();

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("products",
                repo.findAll());

        return "index";
    }

    @GetMapping("/add")
    public String addPage() {

        return "addProduct";
    }

    @PostMapping("/save")
    public String save(Product product) {

        repo.save(product);

        return "redirect:/";
    }

    @GetMapping("/cart/{id}")
    public String addToCart(
            @PathVariable Long id) {

        Product product =
                repo.findById(id).orElse(null);

        if(product != null) {

            cart.add(product);
        }

        return "redirect:/cart";
    }

    @GetMapping("/cart")
    public String cartPage(Model model) {

        model.addAttribute(
                "cartItems",
                cart);

        return "cart";
    }
}