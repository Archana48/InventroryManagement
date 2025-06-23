package com.organicsattva.entity;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Processing {
	    @Id
	    @GeneratedValue
	    private Long id;
	    @Column(name = "6_suta")
	    private String sixsuta;
	    private double sixsutaQuantity;
	    private double sixsutaTotal;
	    private double sixsutaPrice;
	    
	    @Column(name = "5.5_suta")
	    private String fivehalfsuta;
	    private double fivehalfsutaQuantity;
	    private double fivehalfsutaTotal;
	    private double fivehalfsutaPrice;
	    
	    @Column(name = "5_suta")
	    private String fivesuta;
	    private double fivesutaQuantity;  
	    private double fivesutaTotal; 
	    private double fivesutaPrice;
	    
	    @Column(name = "4.75_suta")
	    private String foursevntifysuta;
	    private double foursevntifysutaQuantity;
	    private double foursevntifysutaTotal;
	    private double foursevntifysutaPrice;
	    
	    @Column(name = "4.5_suta")
	    private String fourhalfsuta;
	    private double fourhalfsutaQuantity;
	    private double fourhalfsutaTotal;
	    private double fourhalfsutaPrice;
	    
	    private String ulwa;
	    private double ulwaQuantity;
	    private double ulwaTotal;
	    private double ulwaPrice;
	    
	    private String murrah;
	    private double murrahQuantity;
	    private double murrahTotal;
	    private double murrahPrice;
	    
	    private String thuri;
	    private double thuriQuantity;
	    private double thuriTotal;
	    private double thuriPrice;
	    
	    private String bhusha;
	    private double bhushaQuantity;
	    private double bhushaTotal;
	    private double bhushaPrice;
	    
	    private double totalweight;
	    private double totalcost;
	    
	    
	    @Column(name = "vendor_name")
	    private String vendorName;
	    
	    @Column(name = "batchcode")
	    private long batchcode;
	    
	    @Column(name = "batchsize")
	    private long batchsize;

	    @Column(name = "weightinkg")
	    private double weightinkg;
	    
	    @Column(name = "price")
	    private double price;
	    
	    private double inventoryCost; 
	    private String productName;

		
		public void calculateSutaTotal() {
	        this.sixsutaTotal = this.sixsutaQuantity * this.sixsutaPrice;
	        this.fivehalfsutaTotal = this.fivehalfsutaQuantity * this.fivehalfsutaPrice;
	        this.fivesutaTotal = this.fivesutaQuantity * this.fivesutaPrice;
	    	this.foursevntifysutaTotal = this.foursevntifysutaQuantity * this.foursevntifysutaPrice;
	    	this.fourhalfsutaTotal = this.fourhalfsutaQuantity * this.fourhalfsutaPrice;
	    	this.ulwaTotal = this.ulwaQuantity * this.ulwaPrice;
	    	this.murrahTotal = this.murrahQuantity * this.murrahPrice;
	    	this.thuriTotal = this.thuriQuantity * this.thuriPrice;
	    	this.bhushaTotal  = this.bhushaQuantity * this.bhushaPrice;
	        // Calculate other sutaTotal values in a similar manner
	    }


		public Processing() {
			super();
		}


		

	


		public Processing(Long id, String sixsuta, double sixsutaQuantity, double sixsutaTotal, double sixsutaPrice,
				String fivehalfsuta,double fivehalfsutaQuantity, double fivehalfsutaTotal, double fivehalfsutaPrice, String fivesuta,
				double fivesutaQuantity, double fivesutaTotal, double fivesutaPrice, String foursevntifysuta,
				double foursevntifysutaQuantity, double foursevntifysutaTotal, double foursevntifysutaPrice,
				String fourhalfsuta, double fourhalfsutaQuantity, double fourhalfsutaTotal, double fourhalfsutaPrice,
				String ulwa, double ulwaQuantity, double ulwaTotal, double ulwaPrice, String murrah,
				double murrahQuantity, double murrahTotal, double murrahPrice, String thuri, double thuriQuantity,
				double thuriTotal, double thuriPrice, String bhusha, double bhushaQuantity, double bhushaTotal,
				double bhushaPrice, double totalweight, double totalcost, String vendorName,
				long batchcode, long batchsize, double weightinkg, double price, double inventoryCost,String productName) {
			super();
			this.id = id;
			this.sixsuta = sixsuta;
			this.sixsutaQuantity = sixsutaQuantity;
			this.sixsutaTotal = sixsutaTotal;
			this.fivehalfsuta=fivehalfsuta;
			this.sixsutaPrice = sixsutaPrice;
			this.fivehalfsutaQuantity = fivehalfsutaQuantity;
			this.fivehalfsutaTotal = fivehalfsutaTotal;
			this.fivehalfsutaPrice = fivehalfsutaPrice;
			this.fivesuta = fivesuta;
			this.fivesutaQuantity = fivesutaQuantity;
			this.fivesutaTotal = fivesutaTotal;
			this.fivesutaPrice = fivesutaPrice;
			this.foursevntifysuta = foursevntifysuta;
			this.foursevntifysutaQuantity = foursevntifysutaQuantity;
			this.foursevntifysutaTotal = foursevntifysutaTotal;
			this.foursevntifysutaPrice = foursevntifysutaPrice;
			this.fourhalfsuta = fourhalfsuta;
			this.fourhalfsutaQuantity = fourhalfsutaQuantity;
			this.fourhalfsutaTotal = fourhalfsutaTotal;
			this.fourhalfsutaPrice = fourhalfsutaPrice;
			this.ulwa = ulwa;
			this.ulwaQuantity = ulwaQuantity;
			this.ulwaTotal = ulwaTotal;
			this.ulwaPrice = ulwaPrice;
			this.murrah = murrah;
			this.murrahQuantity = murrahQuantity;
			this.murrahTotal = murrahTotal;
			this.murrahPrice = murrahPrice;
			this.thuri = thuri;
			this.thuriQuantity = thuriQuantity;
			this.thuriTotal = thuriTotal;
			this.thuriPrice = thuriPrice;
			this.bhusha = bhusha;
			this.bhushaQuantity = bhushaQuantity;
			this.bhushaTotal = bhushaTotal;
			this.bhushaPrice = bhushaPrice;
			this.totalweight = totalweight;
			this.totalcost = totalcost;
	
			this.vendorName = vendorName;
			this.batchcode = batchcode;
			this.batchsize = batchsize;
			this.weightinkg = weightinkg;
			this.price = price;
			this.inventoryCost = inventoryCost;
			this.productName=productName;
		}


		public String getProductName() {
			return productName;
		}


		public void setProductName(String productName) {
			this.productName = productName;
		}


		public String getFivehalfsuta() {
			return fivehalfsuta;
		}


		public void setFivehalfsuta(String fivehalfsuta) {
			this.fivehalfsuta = fivehalfsuta;
		}


		public String getSixsuta() {
			return sixsuta;
		}


		public void setSixsuta(String sixsuta) {
			this.sixsuta = sixsuta;
		}


		public String getFivesuta() {
			return fivesuta;
		}


		public void setFivesuta(String fivesuta) {
			this.fivesuta = fivesuta;
		}


		public String getFoursevntifysuta() {
			return foursevntifysuta;
		}


		public void setFoursevntifysuta(String foursevntifysuta) {
			this.foursevntifysuta = foursevntifysuta;
		}


		public String getFourhalfsuta() {
			return fourhalfsuta;
		}


		public void setFourhalfsuta(String fourhalfsuta) {
			this.fourhalfsuta = fourhalfsuta;
		}


		public String getUlwa() {
			return ulwa;
		}


		public void setUlwa(String ulwa) {
			this.ulwa = ulwa;
		}


		public String getMurrah() {
			return murrah;
		}


		public void setMurrah(String murrah) {
			this.murrah = murrah;
		}


		public String getThuri() {
			return thuri;
		}


		public void setThuri(String thuri) {
			this.thuri = thuri;
		}


		public String getBhusha() {
			return bhusha;
		}


		public void setBhusha(String bhusha) {
			this.bhusha = bhusha;
		}


		public double getPrice() {
			return price;
		}


		public void setPrice(double price) {
			this.price = price;
		}


		public void setFivesutaTotal(double fivesutaTotal) {
			this.fivesutaTotal = fivesutaTotal;
		}


		public Long getId() {
			return id;
		}


		public void setId(Long id) {
			this.id = id;
		}


		public double getSixsutaQuantity() {
			return sixsutaQuantity;
		}


		public void setSixsutaQuantity(double sixsutaQuantity) {
			this.sixsutaQuantity = sixsutaQuantity;
			
		}


		public double getSixsutaTotal() {
			return sixsutaTotal;
		}


		public void setSixsutaTotal(double sixsutaTotal) {
			this.sixsutaTotal = sixsutaTotal;
			calculateFiveSutaTotal();
		}


		public double getSixsutaPrice() {
			return sixsutaPrice;
		}


		public void setSixsutaPrice(double sixsutaPrice) {
			this.sixsutaPrice = sixsutaPrice;
		}


		public double getFivehalfsutaQuantity() {
			return fivehalfsutaQuantity;
		}


		public void setFivehalfsutaQuantity(double fivehalfsutaQuantity) {
			this.fivehalfsutaQuantity = fivehalfsutaQuantity;
		}


		public double getFivehalfsutaTotal() {
			return fivehalfsutaTotal;
		}


		public void setFivehalfsutaTotal(double fivehalfsutaTotal) {
			this.fivehalfsutaTotal = fivehalfsutaTotal;
			calculateFiveSutaTotal();
		}


		public double getFivehalfsutaPrice() {
			return fivehalfsutaPrice;
		}


		public void setFivehalfsutaPrice(double fivehalfsutaPrice) {
			this.fivehalfsutaPrice = fivehalfsutaPrice;
		}


		public double getFivesutaQuantity() {
			return fivesutaQuantity;
		}


		

		public double getFivesutaTotal() {
			return fivesutaTotal;
		}


		public void setFivesutaQuantity(double fivesutaQuantity) {
			this.fivesutaQuantity = fivesutaQuantity;
			
		}


		public double getFivesutaPrice() {
			return fivesutaPrice;
		}


		public void setFivesutaPrice(double fivesutaPrice) {
			this.fivesutaPrice = fivesutaPrice;
		}


		public double getFoursevntifysutaQuantity() {
			return foursevntifysutaQuantity;
		}


		public void setFoursevntifysutaQuantity(double foursevntifysutaQuantity) {
			this.foursevntifysutaQuantity = foursevntifysutaQuantity;
		}


		public double getFoursevntifysutaTotal() {
			return foursevntifysutaTotal;
		}


		public void setFoursevntifysutaTotal(double foursevntifysutaTotal) {
			this.foursevntifysutaTotal = foursevntifysutaTotal;
			calculateFiveSutaTotal();
		}


		public double getFoursevntifysutaPrice() {
			return foursevntifysutaPrice;
		}


		public void setFoursevntifysutaPrice(double foursevntifysutaPrice) {
			this.foursevntifysutaPrice = foursevntifysutaPrice;
		}


		public double getFourhalfsutaQuantity() {
			return fourhalfsutaQuantity;
		}


		public void setFourhalfsutaQuantity(double fourhalfsutaQuantity) {
			this.fourhalfsutaQuantity = fourhalfsutaQuantity;
		}


		public double getFourhalfsutaTotal() {
			return fourhalfsutaTotal;
			
		}


		public void setFourhalfsutaTotal(double fourhalfsutaTotal) {
			this.fourhalfsutaTotal = fourhalfsutaTotal;
			calculateFiveSutaTotal();
		}


		public double getFourhalfsutaPrice() {
			return fourhalfsutaPrice;
		}


		public void setFourhalfsutaPrice(double fourhalfsutaPrice) {
			this.fourhalfsutaPrice = fourhalfsutaPrice;
		}


		public double getUlwaQuantity() {
			return ulwaQuantity;
		}


		public void setUlwaQuantity(double ulwaQuantity) {
			this.ulwaQuantity = ulwaQuantity;
		}


		public double getUlwaTotal() {
			return ulwaTotal;
		}


		public void setUlwaTotal(double ulwaTotal) {
			this.ulwaTotal = ulwaTotal;
			calculateFiveSutaTotal();
		}


		public double getUlwaPrice() {
			return ulwaPrice;
		}


		public void setUlwaPrice(double ulwaPrice) {
			this.ulwaPrice = ulwaPrice;
		}


		public double getMurrahQuantity() {
			return murrahQuantity;
		}


		public void setMurrahQuantity(double murrahQuantity) {
			this.murrahQuantity = murrahQuantity;
		}


		public double getMurrahTotal() {
			return murrahTotal;
		}


		public void setMurrahTotal(double murrahTotal) {
			this.murrahTotal = murrahTotal;
			calculateFiveSutaTotal();
		}


		public double getMurrahPrice() {
			return murrahPrice;
		}


		public void setMurrahPrice(double murrahPrice) {
			this.murrahPrice = murrahPrice;
		}


		public double getThuriQuantity() {
			return thuriQuantity;
		}


		public void setThuriQuantity(double thuriQuantity) {
			this.thuriQuantity = thuriQuantity;
		}


		public double getThuriTotal() {
			return thuriTotal;
		}


		public void setThuriTotal(double thuriTotal) {
			this.thuriTotal = thuriTotal;
			calculateFiveSutaTotal();
		}


		public double getThuriPrice() {
			return thuriPrice;
		}


		public void setThuriPrice(double thuriPrice) {
			this.thuriPrice = thuriPrice;
		}


		public double getBhushaQuantity() {
			return bhushaQuantity;
		}


		public void setBhushaQuantity(double bhushaQuantity) {
			this.bhushaQuantity = bhushaQuantity;
		}


		public double getBhushaTotal() {
			return bhushaTotal;
		}


		public void setBhushaTotal(double bhushaTotal) {
			this.bhushaTotal = bhushaTotal;
			calculateFiveSutaTotal();
		}


		public double getBhushaPrice() {
			return bhushaPrice;
		}


		public void setBhushaPrice(double bhushaPrice) {
			this.bhushaPrice = bhushaPrice;
		}


		public double getTotalweight() {
			return totalweight;
		}


		public void setTotalweight(double totalweight) {
			this.totalweight = totalweight;
		}


		public double getTotalcost() {
			return totalcost;
		}


		public void setTotalcost(double totalcost) {
			this.totalcost = totalcost;
		}




		public String getVendorName() {
			return vendorName;
		}


		public void setVendorName(String vendorName) {
			this.vendorName = vendorName;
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


		public double getWeightinkg() {
			return weightinkg;
		}


		public void setWeightinkg(double weightinkg) {
			this.weightinkg = weightinkg;
		}


		public double getInventoryCost() {
			return inventoryCost;
		}


		public void setInventoryCost(double inventoryCost) {
			this.inventoryCost = inventoryCost;
		}
		 public void calculateFiveSutaTotal() {
			 double additionofallsutaTotal=sixsutaTotal + fivehalfsutaTotal + foursevntifysutaTotal + fourhalfsutaTotal + ulwaTotal + murrahTotal + bhushaTotal+thuriTotal;
		       
			
			 if(additionofallsutaTotal==0) {
				 this.fivesutaTotal=0;
		       }
			 else {
				this.fivesutaTotal = inventoryCost - additionofallsutaTotal;
		        calculateFiveSutaPrice();
		        }
		    }

		    private void calculateFiveSutaPrice() {
		        if (fivesutaQuantity != 0) {
		            this.fivesutaPrice = fivesutaTotal / fivesutaQuantity;
		        }else {
		        	fivesutaQuantity=0;
		        }
		    }
		
}