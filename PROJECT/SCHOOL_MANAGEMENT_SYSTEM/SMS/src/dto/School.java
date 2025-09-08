package dto;

public class School {	
	String regdNo;
	String schoolName;
	String status;	
	Address schoolAddress;	
	//Blob Logo;
	
	public School() {
	}

	public School(String regdNo, String schoolName, String status,
			Address schoolAddress) {
		this.regdNo = regdNo;
		this.schoolName = schoolName;
		this.status = status;
		this.schoolAddress = schoolAddress;
	}

	public String getRegdNo() {
		return regdNo;
	}

	public void setRegdNo(String regdNo) {
		this.regdNo = regdNo;
	}

	public String getSchoolName() {
		return schoolName;
	}

	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Address getSchoolAddress() {
		return schoolAddress;
	}

	public void setSchoolAddress(Address schoolAddress) {
		this.schoolAddress = schoolAddress;
	}

	@Override
	public String toString() {
		return "School [regdNo=" + regdNo + ", schoolName=" + schoolName
				+ ", status=" + status + ", schoolAddress=" + schoolAddress.toString()
				+ "]";
	}//tostring()
}//class
