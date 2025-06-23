package com.organicsattva.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class MixingStatus {
    @Id
    @Column(name = "product_name", columnDefinition = "VARCHAR(255) CHARACTER SET utf8 COLLATE utf8_general_ci")
    private String productName;

    private double mixingStockWeight; // Current stock weight

    private String status;
    
	public MixingStatus() {
		super();
	}

	public MixingStatus(String productName, double mixingStockWeight) {
		super();
		this.productName = productName;
		this.mixingStockWeight = mixingStockWeight;
		
		
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public double getMixingStockWeight() {
		return mixingStockWeight;
	}

	public void setMixingStockWeight(double mixingStockWeight) {
		this.mixingStockWeight = mixingStockWeight;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	
	
   
}
