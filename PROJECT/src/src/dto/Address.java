package dto;

public class Address {
	String hno;
	String street;
	String area;
	String city;
	String pincode;
	String phoneNo;
	String email;
	
	public Address() {
		
	}

	public Address(String hno, String street, String area, String city,
			String pincode, String phoneNo, String email) {
		this.hno = hno;
		this.street = street;
		this.area = area;
		this.city = city;
		this.pincode = pincode;
		this.phoneNo = phoneNo;
		this.email = email;
	}

	public String getHno() {
		return hno;
	}

	public void setHno(String hno) {
		this.hno = hno;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Address [hno=" + hno + ", street=" + street + ", area=" + area
				+ ", city=" + city + ", pincode=" + pincode + ", phoneNo="
				+ phoneNo + ", email=" + email + "]";
	}//toString()
}//class
