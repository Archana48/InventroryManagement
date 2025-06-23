package com.organicsattva.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;


@Entity
public class Packaging {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String productType;
	    private String productName;
	    private double productWeight;
	    private String packetName;
	    private double packetWeightkg;
	    private double packetWeightgm;
	    private String laminationName;
	    private double createdPacketQuantity;
		public Packaging() {
			super();
		}
		public Packaging(Long id, String productType, String productName, double productWeight, String packetName,
				double packetWeightkg,double packetWeightgm, String laminationName, double createdPacketQuantity) {
			super();
			this.id = id;
			this.productType = productType;
			this.productName = productName;
			this.productWeight = productWeight;
			this.packetName = packetName;
			this.packetWeightkg = packetWeightkg;
			this.packetWeightgm=packetWeightgm;
			this.laminationName = laminationName;
			this.createdPacketQuantity = createdPacketQuantity;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getProductType() {
			return productType;
		}
		public void setProductType(String productType) {
			this.productType = productType;
		}
		public String getProductName() {
			return productName;
		}
		public void setProductName(String productName) {
			this.productName = productName;
		}
		public double getProductWeight() {
			return productWeight;
		}
		public void setProductWeight(double productWeight) {
			this.productWeight = productWeight;
		}
		public String getPacketName() {
			return packetName;
		}
		public void setPacketName(String packetName) {
			this.packetName = packetName;
		}
		
		public String getLaminationName() {
			return laminationName;
		}
		public void setLaminationName(String laminationName) {
			this.laminationName = laminationName;
		}
		public double getCreatedPacketQuantity() {
			return createdPacketQuantity;
		}
		public void setCreatedPacketQuantity(double createdPacketQuantity) {
			this.createdPacketQuantity = createdPacketQuantity;
		}
		public double getPacketWeightkg() {
			return packetWeightkg;
		}
		public void setPacketWeightkg(double packetWeightkg) {
			this.packetWeightkg = packetWeightkg;
		}
		public double getPacketWeightgm() {
			return packetWeightgm;
		}
		public void setPacketWeightgm(double packetWeightgm) {
			this.packetWeightgm = packetWeightgm;
		}
	    
	    

}
