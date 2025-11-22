package com.cts.enitity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int cataId;
	private String cataName;
	private String descriptions;
	@OneToMany(mappedBy = "category",fetch = FetchType.EAGER)
	private List<Product> products=new ArrayList<Product>();
	public int getCataId() {
		return cataId;
	}
	public void setCataId(int cataId) {
		this.cataId = cataId;
	}
	public String getCataName() {
		return cataName;
	}
	public void setCataName(String cataName) {
		this.cataName = cataName;
	}
	public String getDescriptions() {
		return descriptions;
	}
	public void setDescriptions(String descriptions) {
		this.descriptions = descriptions;
	}
	public List<Product> getProducts() {
		return products;
	}
	public void setProducts(List<Product> products) {
		this.products = products;
	}
	@Override
	public String toString() {
		return "Category [cataId=" + cataId + ", cataName=" + cataName + ", descriptions=" + descriptions
				;
	}
	
}
 