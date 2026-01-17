package com.me.onlineshopping.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.me.onlineshopping.entity.ProductCategory;
import com.me.onlineshopping.repository.ProductCategoryRepository;

@Service
public class ProductCategoryService {

	private static final String UPLOAD_DIR = System.getProperty("user.dir") + "/uploads/category";

	@Autowired
	private ProductCategoryRepository productCategoryRepository;

	public List<ProductCategory> getAllProductCategories() {
		return productCategoryRepository.findAll();
	}

	public ProductCategory saveProductCategory(ProductCategory productCategory, MultipartFile file) throws IOException {
		if (file != null && !file.isEmpty()) {
			String fileName = file.getOriginalFilename();
			Path filePath = Paths.get(UPLOAD_DIR, fileName);
			Files.createDirectories(filePath.getParent());
			Files.write(filePath, file.getBytes());
			productCategory.setCategoryImage(fileName);
		} else {
			ProductCategory pc = getProductCategoryById(productCategory.getId());
			productCategory.setCategoryImage(pc.getCategoryImage()); 
		}
		return productCategoryRepository.save(productCategory);
	}

	public ProductCategory getProductCategoryById(Integer id) {
		return productCategoryRepository.findById(id).orElse(null);
	}

	public void deleteProductCategory(Integer id) throws IOException {
		ProductCategory product = productCategoryRepository.findById(id).orElse(null);
		String fileName = product.getCategoryImage();
		Files.delete(Paths.get(UPLOAD_DIR, fileName));
		productCategoryRepository.deleteById(id);
	}
}