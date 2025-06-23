package com.organicsattva.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class ProductStatus {
    @Id
    @Column(name = "product_name", columnDefinition = "VARCHAR(255) CHARACTER SET utf8 COLLATE utf8_general_ci")
    private String productName; // This should match the product name

    private double stockWeight; // Current stock weight

    private String status;
	public ProductStatus() {
		super();
	}

	public ProductStatus(String productName, double stockWeight) {
		super();
		this.productName = productName;
		this.stockWeight = stockWeight;
	}

	


	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public double getStockWeight() {
		return stockWeight;
	}

	public void setStockWeight(double stockWeight) {
		this.stockWeight = stockWeight;
	}

   
}
