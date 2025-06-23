package com.organicsattva.entity;



import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "packets")
public class Packet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_code")
    private String productCode;
    @Column(name = "product_name") // Add this column
    private String productName;
    
    private double quantity;
    private double mrp;
    private double gst;
    private double dbprice;
	public Packet() {
		super();
	}
	public Packet(Long id, String productCode, String productName, double quantity, double mrp, double gst,
			double dbprice) {
		super();
		this.id = id;
		this.productCode = productCode;
		this.productName = productName;
		this.quantity = quantity;
		this.mrp = mrp;
		this.gst = gst;
		this.dbprice = dbprice;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getProductCode() {
		return productCode;
	}
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public double getQuantity() {
		return quantity;
	}
	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}
	public double getMrp() {
		return mrp;
	}
	public void setMrp(double mrp) {
		this.mrp = mrp;
	}
	public double getGst() {
		return gst;
	}
	public void setGst(double gst) {
		this.gst = gst;
	}
	public double getDbprice() {
		return dbprice;
	}
	public void setDbprice(double dbprice) {
		this.dbprice = dbprice;
	}
   

	

	
}

	
