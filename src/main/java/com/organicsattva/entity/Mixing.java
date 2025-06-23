package com.organicsattva.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
@Entity
public class Mixing {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String productName;
	    private String mixedProductName;
	    private double roastedWeight;
	    private double roastedPrice;
	    private String masalaName;
	    private double masalaQuantity;
	    private String powderName;
	    private double powderQuantity;
	    private String oilName;
	    private double oilQuantity;
	    private double mixedMakhanaWeight;
		public Mixing() {
			super();
		}
		public Mixing(Long id, String productName, String mixedProductName, double roastedWeight, double roastedPrice,
				String masalaName, double masalaQuantity, String powderName, double powderQuantity, String oilName,
				double oilQuantity, double mixedMakhanaWeight) {
			super();
			this.id = id;
			this.productName = productName;
			this.mixedProductName = mixedProductName;
			this.roastedWeight = roastedWeight;
			this.roastedPrice = roastedPrice;
			this.masalaName = masalaName;
			this.masalaQuantity = masalaQuantity;
			this.powderName = powderName;
			this.powderQuantity = powderQuantity;
			this.oilName = oilName;
			this.oilQuantity = oilQuantity;
			this.mixedMakhanaWeight = mixedMakhanaWeight;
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
		public String getMixedProductName() {
			return mixedProductName;
		}
		public void setMixedProductName(String mixedProductName) {
			this.mixedProductName = mixedProductName;
		}
		public double getRoastedWeight() {
			return roastedWeight;
		}
		public void setRoastedWeight(double roastedWeight) {
			this.roastedWeight = roastedWeight;
		}
		public double getRoastedPrice() {
			return roastedPrice;
		}
		public void setRoastedPrice(double roastedPrice) {
			this.roastedPrice = roastedPrice;
		}
		public String getMasalaName() {
			return masalaName;
		}
		public void setMasalaName(String masalaName) {
			this.masalaName = masalaName;
		}
		public double getMasalaQuantity() {
			return masalaQuantity;
		}
		public void setMasalaQuantity(double masalaQuantity) {
			this.masalaQuantity = masalaQuantity;
		}
		public String getPowderName() {
			return powderName;
		}
		public void setPowderName(String powderName) {
			this.powderName = powderName;
		}
		public double getPowderQuantity() {
			return powderQuantity;
		}
		public void setPowderQuantity(double powderQuantity) {
			this.powderQuantity = powderQuantity;
		}
		public String getOilName() {
			return oilName;
		}
		public void setOilName(String oilName) {
			this.oilName = oilName;
		}
		public double getOilQuantity() {
			return oilQuantity;
		}
		public void setOilQuantity(double oilQuantity) {
			this.oilQuantity = oilQuantity;
		}
		public double getMixedMakhanaWeight() {
			return mixedMakhanaWeight;
		}
		public void setMixedMakhanaWeight(double mixedMakhanaWeight) {
			this.mixedMakhanaWeight = mixedMakhanaWeight;
		}
		
	    
	    
}
