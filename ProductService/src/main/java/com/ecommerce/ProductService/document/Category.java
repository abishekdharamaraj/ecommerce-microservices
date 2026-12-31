package com.ecommerce.ProductService.document;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document
public class Category extends date{
	
	@Field("Category_id")
	private String id;
	
	private String name;
	

}
