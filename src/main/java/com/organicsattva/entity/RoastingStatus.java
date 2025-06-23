package com.organicsattva.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class RoastingStatus {
    @Id
    @Column(name = "product_name", columnDefinition = "VARCHAR(255) CHARACTER SET utf8 COLLATE utf8_general_ci")
    private String productName; // This should match the product name

    private double roastingStockWeight; // Current stock weight
    
    private String status;

	public RoastingStatus() {
		super();
	}

	public RoastingStatus(String productName, double roastingStockWeight) {
		super();
		this.productName = productName;
		this.roastingStockWeight = roastingStockWeight;
	
	
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public double getRoastingStockWeight() {
		return roastingStockWeight;
	}

	public void setRoastingStockWeight(double roastingStockWeight) {
		this.roastingStockWeight = roastingStockWeight;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	
	
   
}
