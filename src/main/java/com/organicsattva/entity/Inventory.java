package com.organicsattva.entity;

import java.time.LocalDate;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Inventory {
	    @Id
	    @GeneratedValue
	    private Long id;
	    private String vendorId;
	    private String vendorName;
	    private String warehouseId;
	    private String productName;
	    private LocalDate date;
	    private long batchcode;
	    private long batchsize;
	    private double totalWeightKg;
	    private double totalWeightGm;  
	    private double inventoryCost; 
	    private double averageWeightKg;  
	    private double averageWeightGm;
	    private double stockWeight;
		public Inventory() {
			super();
		}
		public Inventory(Long id, String vendorId, String vendorName, String warehouseId, String productName,
				LocalDate date, long batchcode, long batchsize, double totalWeightKg, double totalWeightGm,
				double inventoryCost, double averageWeightKg, double averageWeightGm, double stockWeight) {
			super();
			this.id = id;
			this.vendorId = vendorId;
			this.vendorName = vendorName;
			this.warehouseId = warehouseId;
			this.productName = productName;
			this.date = date;
			this.batchcode = batchcode;
			this.batchsize = batchsize;
			this.totalWeightKg = totalWeightKg;
			this.totalWeightGm = totalWeightGm;
			this.inventoryCost = inventoryCost;
			this.averageWeightKg = averageWeightKg;
			this.averageWeightGm = averageWeightGm;
			this.stockWeight = stockWeight;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getVendorId() {
			return vendorId;
		}
		public void setVendorId(String vendorId) {
			this.vendorId = vendorId;
		}
		public String getVendorName() {
			return vendorName;
		}
		public void setVendorName(String vendorName) {
			this.vendorName = vendorName;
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
		public long getBatchcode() {
			return batchcode;
		}
		public void setBatchcode(long batchcode) {
			this.batchcode = batchcode;
		}
		public long getBatchsize() {
			return batchsize;
		}
		public void setBatchsize(long batchsize) {
			this.batchsize = batchsize;
		}
		public double getTotalWeightKg() {
			return totalWeightKg;
		}
		public void setTotalWeightKg(double totalWeightKg) {
			this.totalWeightKg = totalWeightKg;
		}
		public double getTotalWeightGm() {
			return totalWeightGm;
		}
		public void setTotalWeightGm(double totalWeightGm) {
			this.totalWeightGm = totalWeightGm;
		}
		public double getInventoryCost() {
			return inventoryCost;
		}
		public void setInventoryCost(double inventoryCost) {
			this.inventoryCost = inventoryCost;
		}
		public double getAverageWeightKg() {
			return averageWeightKg;
		}
		public void setAverageWeightKg(double averageWeightKg) {
			this.averageWeightKg = averageWeightKg;
		}
		public double getAverageWeightGm() {
			return averageWeightGm;
		}
		public void setAverageWeightGm(double averageWeightGm) {
			this.averageWeightGm = averageWeightGm;
		}
		public double getStockWeight() {
			return stockWeight;
		}
		public void setStockWeight(double stockWeight) {
			this.stockWeight = stockWeight;
		}
		
}
