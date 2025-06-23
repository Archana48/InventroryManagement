package com.organicsattva.entity;



import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Warehouse {
	    @Id
	    @GeneratedValue
	    private Long id;
	   
	   private String warehouseId;
	   private String warehousename;
	  private String warehouseaddress;
	public Warehouse() {
		super();
	}
	public Warehouse(Long id, String warehouseId, String warehousename, String warehouseaddress) {
		super();
		this.id = id;
		this.warehouseId = warehouseId;
		this.warehousename = warehousename;
		this.warehouseaddress = warehouseaddress;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getWarehouseId() {
		return warehouseId;
	}
	public void setWarehouseId(String warehouseId) {
		this.warehouseId = warehouseId;
	}
	public String getWarehousename() {
		return warehousename;
	}
	public void setWarehousename(String warehousename) {
		this.warehousename = warehousename;
	}
	public String getWarehouseaddress() {
		return warehouseaddress;
	}
	public void setWarehouseaddress(String warehouseaddress) {
		this.warehouseaddress = warehouseaddress;
	}
	
	  
		
}
