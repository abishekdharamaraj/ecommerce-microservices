package com.ecommerce.ProductService.document;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

public abstract class date {
	
	@CreatedDate
	private LocalDateTime createddate;
	
	public date() {
		super();
	}

	public date(LocalDateTime createddate, LocalDateTime updateddate) {
		super();
		this.createddate = createddate;
		this.updateddate = updateddate;
	}

	public LocalDateTime getCreateddate() {
		return createddate;
	}

	public void setCreateddate(LocalDateTime createddate) {
		this.createddate = createddate;
	}

	public LocalDateTime getUpdateddate() {
		return updateddate;
	}

	public void setUpdateddate(LocalDateTime updateddate) {
		this.updateddate = updateddate;
	}

	@LastModifiedDate
	private LocalDateTime updateddate;

}
