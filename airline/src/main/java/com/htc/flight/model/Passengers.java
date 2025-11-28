package com.htc.flight.model;

import java.util.Objects;

public class Passengers {
	private String profileId;
	private String password;
	private String firstName;
	private String lastName;
	private String address;
	private long phNo;
	private String emailId;
	public Passengers(String profileId, String password, String firstName, String lastName, String address, long phNo,
			String emailId) {
		super();
		this.profileId = profileId;
		this.password = password;
		this.firstName = firstName;
		this.lastName = lastName;
		this.address = address;
		this.phNo = phNo;
		this.emailId = emailId;
	}
	public Passengers() {
		super();
	}
	public String getProfileId() {
		return profileId;
	}
	public void setProfileId(String profileId) {
		this.profileId = profileId;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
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
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public long getPhNo() {
		return phNo;
	}
	public void setPhNo(long phNo) {
		this.phNo = phNo;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	
	
	@Override
	public String toString() {
		return "Passengers [profileId=" + profileId + ", password=" + password + ", firstName=" + firstName
				+ ", lastName=" + lastName + ", address=" + address + ", phNo=" + phNo + ", emailId=" + emailId + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(profileId);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Passengers other = (Passengers) obj;
		return Objects.equals(profileId, other.profileId);
	}
	
	
}
