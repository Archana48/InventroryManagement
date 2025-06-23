package com.organicsattva.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Customer {

    @Id
    @GeneratedValue
    private Long id;
    private String customerName;
    private String email;
    private long phoneno;
    private  String address;
    private  String country;
    private  String state;
    private  int statecode;
    private  String city;
    private  long pincode;
  
    private String salesPerson;
    private String customerGST;
	public Customer() {
		super();
	}
	public Customer(Long id, String customerName, String email, long phoneno, String address, String country, String state,
			int statecode, String city, long pincode, String salesPerson, String customerGST) {
		super();
		this.id = id;
		this.customerName = customerName;
		this.email = email;
		this.phoneno = phoneno;
		this.address = address;
		this.country = country;
		this.state = state;
		this.statecode = statecode;
		this.city = city;
		this.pincode = pincode;
		this.salesPerson = salesPerson;
		this.customerGST = customerGST;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public long getPhoneno() {
		return phoneno;
	}
	public void setPhoneno(long phoneno) {
		this.phoneno = phoneno;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public int getStatecode() {
		return statecode;
	}
	public void setStatecode(int statecode) {
		this.statecode = statecode;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public long getPincode() {
		return pincode;
	}
	public void setPincode(long pincode) {
		this.pincode = pincode;
	}
	
	public String getSalesPerson() {
		return salesPerson;
	}
	public void setSalesPerson(String salesPerson) {
		this.salesPerson = salesPerson;
	}
	public String getCustomerGST() {
		return customerGST;
	}
	public void setCustomerGST(String customerGST) {
		this.customerGST = customerGST;
	}

   
}