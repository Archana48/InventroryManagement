package com.organicsattva.entity;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "sales")
public class Sales {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "customer_name")
    private String customerName;
    
    @Column(name = "warehouse_name")
    private String warehouseName;


    @Column(name = "sale_date")
    private LocalDate saleDate;

    @Column(name = "description")
    private String description;

    @Column(name = "unit")
    private int unit;

    @Column(name = "quantity_per_unit")
    private int quantityPerUnit;

    private double totalWeightkg;
    
    private double totalWeightgm;
    @Column(name = "product_weight")
    private String productWeight;
    
    private double totalProduct;

	public Sales() {
		super();
	}

	public Sales(Long id, String productName, String customerName, String warehouseName, LocalDate saleDate,
			String description, int unit, int quantityPerUnit, double totalWeightkg, double totalWeightgm,
			String productWeight, double totalProduct) {
		super();
		this.id = id;
		this.productName = productName;
		this.customerName = customerName;
		this.warehouseName = warehouseName;
		this.saleDate = saleDate;
		this.description = description;
		this.unit = unit;
		this.quantityPerUnit = quantityPerUnit;
		this.totalWeightkg = totalWeightkg;
		this.totalWeightgm = totalWeightgm;
		this.productWeight = productWeight;
		this.totalProduct = totalProduct;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getWarehouseName() {
		return warehouseName;
	}

	public void setWarehouseName(String warehouseName) {
		this.warehouseName = warehouseName;
	}

	public LocalDate getSaleDate() {
		return saleDate;
	}

	public void setSaleDate(LocalDate saleDate) {
		this.saleDate = saleDate;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getUnit() {
		return unit;
	}

	public void setUnit(int unit) {
		this.unit = unit;
	}

	public int getQuantityPerUnit() {
		return quantityPerUnit;
	}

	public void setQuantityPerUnit(int quantityPerUnit) {
		this.quantityPerUnit = quantityPerUnit;
	}

	public double getTotalWeightkg() {
		return totalWeightkg;
	}

	public void setTotalWeightkg(double totalWeightkg) {
		this.totalWeightkg = totalWeightkg;
	}

	public double getTotalWeightgm() {
		return totalWeightgm;
	}

	public void setTotalWeightgm(double totalWeightgm) {
		this.totalWeightgm = totalWeightgm;
	}

	public String getProductWeight() {
		return productWeight;
	}

	public void setProductWeight(String productWeight) {
		this.productWeight = productWeight;
	}

	public double getTotalProduct() {
		return totalProduct;
	}

	public void setTotalProduct(double totalProduct) {
		this.totalProduct = totalProduct;
	}

	
	
}