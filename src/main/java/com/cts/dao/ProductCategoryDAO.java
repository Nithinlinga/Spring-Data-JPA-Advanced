package com.cts.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.cts.enitity.Category;
import com.cts.enitity.Product;
import com.cts.repository.CategoryRepository;
import com.cts.repository.ProductRepository;

import jakarta.transaction.Transactional;

@Repository
public class ProductCategoryDAO {
	
	@Autowired
	ProductRepository prodRepo;
	@Autowired
	CategoryRepository catRepo;
	
	public Category addCategory(Category cat) {
		return catRepo.save(cat);
	}
	
	public Product addProduct(Product product, int categoryId) {
		Category category = catRepo.findById(categoryId).orElse(null);
		if(category==null) {
			System.out.println("Category not found"); return null;
		}
		product.setCategory(category);
		category.getProducts().add(product);
		return prodRepo.save(product);
	}
	@Transactional
	public Category getCategory(int id) {
		if(!catRepo.existsById(id)) {
			return null;
		}
		else {
			return catRepo.findById(id).orElse(null);
		}
		
	}

}
