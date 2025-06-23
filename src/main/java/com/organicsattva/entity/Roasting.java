package com.organicsattva.entity;

import java.text.DecimalFormat;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Roasting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String productName;
    private double dryMakhanaWeight;
    private double dryPrice;
    private double roastedWeight;
    private double roastedPrice;

    public Roasting() {
    }

    public Roasting(String productName, double dryMakhanaWeight, double dryPrice, double roastedWeight) {
        this.productName = productName;
        this.dryMakhanaWeight = dryMakhanaWeight;
        this.dryPrice = dryPrice;
        this.roastedWeight = roastedWeight;
        calculateRoastedPrice(); // Calculate roastedPrice during object creation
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

    public double getDryMakhanaWeight() {
        return dryMakhanaWeight;
    }

    public void setDryMakhanaWeight(double dryMakhanaWeight) {
        this.dryMakhanaWeight = dryMakhanaWeight;
        calculateRoastedPrice(); // Recalculate roastedPrice when dryMakhanaWeight is set
    }

    public double getDryPrice() {
        return dryPrice;
    }

    public void setDryPrice(double dryPrice) {
        this.dryPrice = dryPrice;
        calculateRoastedPrice(); // Recalculate roastedPrice when dryPrice is set
    }

    public double getRoastedWeight() {
        return roastedWeight;
    }

    public void setRoastedWeight(double roastedWeight) {
        this.roastedWeight = roastedWeight;
        calculateRoastedPrice(); // Recalculate roastedPrice when roastedWeight is set
    }

    public double getRoastedPrice() {
        return roastedPrice;
    }

    // Calculate roastedPrice based on the formula
    private void calculateRoastedPrice() {
        if (dryMakhanaWeight != 0 && dryPrice != 0 && roastedWeight != 0) {
            roastedPrice = (dryMakhanaWeight * dryPrice) / roastedWeight;
            // Format the roastedPrice to 4 decimal places
            DecimalFormat df = new DecimalFormat("#.####");
            roastedPrice = Double.parseDouble(df.format(roastedPrice));
        } else {
            roastedPrice = 0; // Set to 0 if any of the fields are 0 to avoid NaN
        }
    }
}
