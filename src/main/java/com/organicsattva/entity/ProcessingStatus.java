package com.organicsattva.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class ProcessingStatus {
    @Id
    @Column(name = "product_name", columnDefinition = "VARCHAR(255) CHARACTER SET utf8 COLLATE utf8_general_ci")
    private String productName; // This should match the product name

    private double processingStockWeight; // Current stock weight
    
    
    private String status;
    
	public ProcessingStatus() {
		super();
	}

	public ProcessingStatus(String productName, double processingStockWeight) {
		super();
		this.productName = productName;
		this.processingStockWeight = processingStockWeight;
		
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public double getProcessingStockWeight() {
		return processingStockWeight;
	}

	public void setProcessingStockWeight(double processingStockWeight) {
		this.processingStockWeight = processingStockWeight;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	
   
}
