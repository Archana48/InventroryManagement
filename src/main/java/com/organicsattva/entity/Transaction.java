package com.organicsattva.entity;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "transaction")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Change this strategy if needed
    @Column(name = "transaction_id")
    private Long transactionId;
    private String vendorId;
    private String warehouseId;
    private String productName;
    private LocalDate date;
    private double totalWeight;
    private double stockWeight;
    private String vendorName;
    private String warehouseName;
    @Column(name = "status")
    private String status; // You can choose the appropriate data type for status
	public Transaction() {
		super();
	}
	public Transaction(Long transactionId, String vendorId, String warehouseId, String productName, LocalDate date,
			double totalWeight, double stockWeight, String vendorName, String warehouseName, String status) {
		super();
		this.transactionId = transactionId;
		this.vendorId = vendorId;
		this.warehouseId = warehouseId;
		this.productName = productName;
		this.date = date;
		this.totalWeight = totalWeight;
		this.stockWeight = stockWeight;
		this.vendorName = vendorName;
		this.warehouseName = warehouseName;
		this.status = status;
	}
	public Long getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(Long transactionId) {
		this.transactionId = transactionId;
	}
	public String getVendorId() {
		return vendorId;
	}
	public void setVendorId(String vendorId) {
		this.vendorId = vendorId;
	}
	public String getWarehouseId() {
		return warehouseId;
	}
	public void setWarehouseId(String warehouseId) {
		this.warehouseId = warehouseId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public double getTotalWeight() {
		return totalWeight;
	}
	public void setTotalWeight(double totalWeight) {
		this.totalWeight = totalWeight;
	}
	public double getStockWeight() {
		return stockWeight;
	}
	public void setStockWeight(double stockWeight) {
		this.stockWeight = stockWeight;
	}
	public String getVendorName() {
		return vendorName;
	}
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}
	public String getWarehouseName() {
		return warehouseName;
	}
	public void setWarehouseName(String warehouseName) {
		this.warehouseName = warehouseName;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	

}
