package com.organicsattva.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String prefix;
    private String vendorId;
    private String vendorName;

    @Column(unique = true)
    private String email;
    private long phoneno;
    private  String address;
    private  String country;
    private  String state;
    private  int statecode;
    private  String city;
    private  long pincode;
  
    private String contactPerson;
    private long gstNo;
    private long tanNo;
    private long accountNo;
    private String accountName;
    private String branchName;
    private String ifscCode;
	public Vendor() {
		super();
	}
	public Vendor(Long id, String prefix, String vendorId, String vendorName, String email, long phoneno,
			String address, String country, String state, int statecode, String city, long pincode,
			String contactPerson, long gstNo, long tanNo, long accountNo, String accountName, String branchName,
			String ifscCode) {
		super();
		this.id = id;
		this.prefix = prefix;
		this.vendorId = vendorId;
		this.vendorName = vendorName;
		this.email = email;
		this.phoneno = phoneno;
		this.address = address;
		this.country = country;
		this.state = state;
		this.statecode = statecode;
		this.city = city;
		this.pincode = pincode;
		this.contactPerson = contactPerson;
		this.gstNo = gstNo;
		this.tanNo = tanNo;
		this.accountNo = accountNo;
		this.accountName = accountName;
		this.branchName = branchName;
		this.ifscCode = ifscCode;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getPrefix() {
		return prefix;
	}
	public void setPrefix(String prefix) {
		this.prefix = prefix;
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
	public String getContactPerson() {
		return contactPerson;
	}
	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}
	public long getGstNo() {
		return gstNo;
	}
	public void setGstNo(long gstNo) {
		this.gstNo = gstNo;
	}
	public long getTanNo() {
		return tanNo;
	}
	public void setTanNo(long tanNo) {
		this.tanNo = tanNo;
	}
	public long getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(long accountNo) {
		this.accountNo = accountNo;
	}
	public String getAccountName() {
		return accountName;
	}
	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getIfscCode() {
		return ifscCode;
	}
	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}
	
}