package com.me.onlineshopping.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.me.onlineshopping.entity.Product;
import com.me.onlineshopping.repository.ProductRepository;

@Service
public class ProductService {

	private static final String UPLOAD_DIR = System.getProperty("user.dir") + "/uploads";

	@Autowired
	private ProductRepository productRepository;

	public List<Product> getAllProducts() {
		return productRepository.findAll();
	}

	public Product saveProduct(Product product, MultipartFile file) throws IOException {
		if (!file.isEmpty()) {
			String fileName = file.getOriginalFilename();
			Path filePath = Paths.get(UPLOAD_DIR, fileName);
			Files.createDirectories(filePath.getParent());
			Files.write(filePath, file.getBytes());
			product.setProductImage(fileName);
		} else {
			Product p = getProductById(product.getId());
			product.setProductImage(p.getProductImage()); 
		}
		return productRepository.save(product);
	}

	public Product getProductById(Integer id) {
		return productRepository.findById(id).orElse(null);
	}

	public void deleteProduct(Integer id) throws IOException {
		Product product = productRepository.findById(id).orElse(null);
		String fileName = product.getProductImage();
		Files.delete(Paths.get(UPLOAD_DIR, fileName));
		productRepository.deleteById(id);
	}
	
	public List<Product> getAllProductsByCategory(String categoryName) {
		return productRepository.findProductByProductType(categoryName);
	}

}