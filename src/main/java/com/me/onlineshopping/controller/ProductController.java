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

import com.me.onlineshopping.entity.Product;
import com.me.onlineshopping.service.ProductCategoryService;
import com.me.onlineshopping.service.ProductService;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;
    
    @Autowired
    private ProductCategoryService productCategoryService;
    
    @GetMapping("/display")
    public String getAllProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "admin-products";
    }

    @GetMapping("/create")
    public String createProductForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", productCategoryService.getAllProductCategories());
        return "create-product";
    }

    @PostMapping("/create")
    public String saveProduct(Product product, @RequestParam("productImageFile") MultipartFile file) throws IOException {
        productService.saveProduct(product, file);
        return "redirect:/products/display";
    }

    @GetMapping("/edit/{id}")
    public String editProductForm(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("product", productService.getProductById(id));
        model.addAttribute("categories", productCategoryService.getAllProductCategories());
        return "edit-product";
    }

    @PostMapping("/update/{id}")
    public String updateProduct(@PathVariable("id") Integer id, Product product, @RequestParam("productImageFile") MultipartFile file) throws IOException {
        product.setId(id);
        productService.saveProduct(product, file);
        return "redirect:/products/display";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Integer id) throws IOException {
        productService.deleteProduct(id);
        return "redirect:/products/display";
    }
    
    @GetMapping("/display-details/{name}")
    public String getProductDetails(@PathVariable("name") String categoryName, Model model) {
    	model.addAttribute("categoryName",categoryName);
        model.addAttribute("products", productService.getAllProductsByCategory(categoryName));
        return "product-details";
    }
    
}