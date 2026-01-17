package com.me.onlineshopping.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.me.onlineshopping.entity.ProductCategory;
import com.me.onlineshopping.service.ProductCategoryService;

@Controller
@RequestMapping("/category")
public class ProductCategoryController {

    @Autowired
    private ProductCategoryService productCategoryService;

    @GetMapping("/display")
    public String getAllProductCategories(Model model) {
        model.addAttribute("categories", productCategoryService.getAllProductCategories());
        return "admin-category";
    }

    @GetMapping("/create")
    public String createProductCategoryForm(Model model) {
        model.addAttribute("category", new ProductCategory());
        return "create-category";
    }

    @PostMapping("/create")
    public String saveProductCategory(ProductCategory productCategory, @RequestParam("categoryImageFile") MultipartFile file) throws IOException {
    	productCategoryService.saveProductCategory(productCategory, file);
        return "redirect:/category/display";
    }

    @GetMapping("/edit/{id}")
    public String editProductCategoryForm(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("category", productCategoryService.getProductCategoryById(id));
        return "edit-category";
    }

    @PostMapping("/update/{id}")
    public String updateProductCategory(@PathVariable("id") Integer id, ProductCategory productCategory, @RequestParam("categoryImageFile") MultipartFile file) throws IOException {
    	productCategory.setId(id);
        productCategoryService.saveProductCategory(productCategory, file);
        return "redirect:/category/display";
    }

    @GetMapping("/delete/{id}")
    public String deleteProductCategory(@PathVariable("id") Integer id) throws IOException {
    	productCategoryService.deleteProductCategory(id);
        return "redirect:/category/display";
    }
}