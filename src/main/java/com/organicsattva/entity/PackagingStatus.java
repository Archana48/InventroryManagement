package com.organicsattva.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class PackagingStatus {
	@Id
	@Column(name = "product_name", columnDefinition = "VARCHAR(255) CHARACTER SET utf8 COLLATE utf8_general_ci")
    private String productName; // This should match the product name

    private double mixingStockWeight; // Current stock weight

	
	private double packetQuantity;
	
	private String status;
	
	 private String productType;


	public PackagingStatus() {
		super();
	}


	public PackagingStatus(String productName, double mixingStockWeight, double packetQuantity,String productType) {
		super();
		this.productName = productName;
		this.mixingStockWeight = mixingStockWeight;
		this.packetQuantity = packetQuantity;
		this.productType=productType;
	}


	public String getProductType() {
		return productType;
	}


	public void setProductType(String productType) {
		this.productType = productType;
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


	public double getMixingStockWeight() {
		return mixingStockWeight;
	}


	public void setMixingStockWeight(double mixingStockWeight) {
		this.mixingStockWeight = mixingStockWeight;
	}


	public double getPacketQuantity() {
		return packetQuantity;
	}


	public void setPacketQuantity(double packetQuantity) {
		this.packetQuantity = packetQuantity;
	}
	
	
   
}
