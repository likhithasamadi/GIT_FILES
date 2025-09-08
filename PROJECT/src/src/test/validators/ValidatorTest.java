package test.validators;

import validators.Validator;

public class ValidatorTest {

	public static void testIsValidRegdNo(String sRegdNo) {
		p("\n\ntestIsValidRegdNo() : Begins...");
		p("Test Data   : " + sRegdNo);
		p("Test Result : " + Validator.isValidRegdNo(sRegdNo));
	}//testIsValidRegdNo()
	
	public static void testIsValidSchoolName(String sSchoolName){
		p("\n\ntestIsValidSchoolName() : Begins...");
		p("Test Data   : " + sSchoolName);
		p("Test Result : " + Validator.isValidSchoolName(sSchoolName));
	}//testIsValidSchoolName()
	
	public static void testIsValidStatus(String sStatus){
		p("\n\ntestIsValidStatus() : Begins...");
		p("Test Data   : " + sStatus);
		p("Test Result : " + Validator.isValidStatus(sStatus));
	}//testIsValidStatus()
	
	public static void testIsValidHno(String sHno){
		p("\n\ntestIsValidHno() : Begins...");
		p("Test Data   : " + sHno);
		p("Test Result : " + Validator.isValidHno(sHno));
	}//testIsValidHno()
	
	public static void testIsValidStreet(String sStreet){
		p("\n\ntestIsValidStreet() : Begins...");
		p("Test Data   : " + sStreet);
		p("Test Result : " + Validator.isValidStreet(sStreet));
	}//testIsValidStreet()

	public static void testIsValidArea(String sArea){
		p("\n\ntestIsValidArea() : Begins...");
		p("Test Data   : " + sArea);
		p("Test Result : " + Validator.isValidArea(sArea));
	}//testIsValidArea()

	public static void testIsValidCity(String sCity){
		p("\n\ntestIsValidCity() : Begins...");
		p("Test Data   : " + sCity);
		p("Test Result : " + Validator.isValidCity(sCity));
	}//testIsValidCity()

	public static void testIsValidPinCode(String sPinCode){
		p("\n\ntestIsValidPinCode() : Begins...");
		p("Test Data   : " + sPinCode);
		p("Test Result : " + Validator.isValidPinCode(sPinCode));
	}//testIsValidPinCode()

	public static void testisValidPhoneNo(String sPhoneNo, int length){
		p("\n\ntestIsValidPhoneNo() : Begins...");
		p("Test Data   : " + sPhoneNo);
		p("Test Result : " + Validator.isValidPhoneNo(sPhoneNo, length));
	}//testIsValidPhoneNo()

	
	public static void main(String arsg[]){
		testIsValidRegdNo("REGD0001");
		testIsValidRegdNo("REGD001");
		testIsValidRegdNo("REFD0001");		
		
		testIsValidSchoolName("HARI HARAN SCHOOL");
		testIsValidSchoolName("HARI,HARAN-SCHOOL");
		testIsValidSchoolName("HARI,HARAN-SCHOOL122");
		
		testIsValidStatus("RUNNING");
		testIsValidStatus("CLOSED");
		testIsValidStatus("NOT RUNNING");
		
		testIsValidHno(null);
		testIsValidHno("");
		testIsValidHno("ABCD");
		testIsValidHno("ABCD-123");
		
		testIsValidStreet("");
		testIsValidStreet("STREET1");
		testIsValidStreet(",,,,");
		testIsValidStreet("AACHAARI VARI STREET");
		
		testIsValidArea(null);
		testIsValidArea("");
		testIsValidArea("12333");
		testIsValidArea("VR NAGAR");
		
		testIsValidCity(null);
		testIsValidCity("");
		testIsValidCity("12345");
		testIsValidCity(",,,,,");
		testIsValidCity("HYDERABAD");
		testIsValidCity("BENGALURU NORTH");
		
		testIsValidPinCode(null);
		testIsValidPinCode("");
		testIsValidPinCode("ABCDE");
		testIsValidPinCode(",,,,,");
		testIsValidPinCode("1234567890");
		testIsValidPinCode("123456");
		
		
		testisValidPhoneNo(null, 13);
		testisValidPhoneNo("", 13);
		testisValidPhoneNo(",,,,", 13);
		testisValidPhoneNo("+++12345", 13);
		testisValidPhoneNo("+12345678901234", 13);
		testisValidPhoneNo("+1234567890123", 13);
		
	}//main()
	
	private static void p(String s){
		System.out.println(s);
	}
}//class
