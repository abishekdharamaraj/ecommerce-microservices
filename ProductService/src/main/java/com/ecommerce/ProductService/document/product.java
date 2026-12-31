package com.ecommerce.ProductService.document;

import java.math.BigDecimal;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "products")
public class product extends date {
	
	public product() {
		super();
	}

	public product(String id, String name, BigDecimal price, String categoryid) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.categoryid = categoryid;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public String getCategoryid() {
		return categoryid;
	}

	public void setCategoryid(String categoryid) {
		this.categoryid = categoryid;
	}

	@Id
	private String id;
	
	private String name;
	
	private BigDecimal price;
	
	private String categoryid;
	
}
