package com.organicsattva.dto;

public class RegisterRequest {

    private String firstName;
    private String lastName;
    private String contactNumber;
    private String email;
    private String password;
    private String roles;

    public RegisterRequest(String firstName,String lastName, String contactNumber, String email, String password, String roles) {
        this.firstName = firstName;
        this.lastName=lastName;
        this.contactNumber = contactNumber;
        this.email = email;
        this.password = password;
        this.roles = roles;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }

    

    public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

	@Override
	public String toString() {
		return "RegisterRequest [firstName=" + firstName + ", lastName=" + lastName + ", contactNumber=" + contactNumber
				+ ", email=" + email + ", password=" + password + ", roles=" + roles + "]";
	}

  
}
