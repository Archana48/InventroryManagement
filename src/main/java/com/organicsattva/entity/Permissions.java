package com.organicsattva.entity;



import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Permissions {
	    @Id
	    @GeneratedValue
	    private Long id;

	   private String email;
	   
	   @Column(name = "inventory")
	    private Boolean inventory;

	    @Column(name = "sales")
	    private Boolean sales;

	    @Column(name = "production")
	    private Boolean production;

	    @Column(name = "roasting")
	    private Boolean roasting;
	    
        @Column(name = "mixing")
	    private Boolean mixing;
        
        @Column(name = "packaging")
	    private Boolean packaging;
        
	    @Column(name = "processing")
	    private Boolean processing;
	    
	    @Column(name = "transaction")
	    private Boolean transaction;
	    
	    @Column(name = "inventorystatus")
	    private Boolean inventorystatus;
	    
	    @Column(name = "customer")
	    private Boolean customer;
	    
	    @Column(name = "vendor")
	    private Boolean vendor;
	    
	    @Column(name = "warehouse")
	    private Boolean warehouse;


	public Permissions() {
		super();
	}


	public Permissions(Long id, String email, Boolean inventory, Boolean sales, Boolean production, Boolean roasting,
			Boolean mixing, Boolean packaging, Boolean processing, Boolean transaction, Boolean inventorystatus,
			Boolean customer, Boolean vendor, Boolean warehouse) {
		super();
		this.id = id;
		this.email = email;
		this.inventory = inventory;
		this.sales = sales;
		this.production = production;
		this.roasting = roasting;
		this.mixing = mixing;
		this.packaging = packaging;
		this.processing = processing;
		this.transaction = transaction;
		this.inventorystatus = inventorystatus;
		this.customer = customer;
		this.vendor = vendor;
		this.warehouse = warehouse;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public Boolean getInventory() {
		return inventory;
	}


	public void setInventory(Boolean inventory) {
		this.inventory = inventory;
	}


	public Boolean getSales() {
		return sales;
	}


	public void setSales(Boolean sales) {
		this.sales = sales;
	}


	public Boolean getProduction() {
		return production;
	}


	public void setProduction(Boolean production) {
		this.production = production;
	}


	public Boolean getRoasting() {
		return roasting;
	}


	public void setRoasting(Boolean roasting) {
		this.roasting = roasting;
	}


	public Boolean getMixing() {
		return mixing;
	}


	public void setMixing(Boolean mixing) {
		this.mixing = mixing;
	}


	public Boolean getPackaging() {
		return packaging;
	}


	public void setPackaging(Boolean packaging) {
		this.packaging = packaging;
	}


	public Boolean getProcessing() {
		return processing;
	}


	public void setProcessing(Boolean processing) {
		this.processing = processing;
	}


	public Boolean getTransaction() {
		return transaction;
	}


	public void setTransaction(Boolean transaction) {
		this.transaction = transaction;
	}


	public Boolean getInventorystatus() {
		return inventorystatus;
	}


	public void setInventorystatus(Boolean inventorystatus) {
		this.inventorystatus = inventorystatus;
	}


	public Boolean getCustomer() {
		return customer;
	}


	public void setCustomer(Boolean customer) {
		this.customer = customer;
	}


	public Boolean getVendor() {
		return vendor;
	}


	public void setVendor(Boolean vendor) {
		this.vendor = vendor;
	}


	public Boolean getWarehouse() {
		return warehouse;
	}


	public void setWarehouse(Boolean warehouse) {
		this.warehouse = warehouse;
	}

	
		
}
