package test.validators;

import validators.Validator;

public class ValidatorTest1 {

	public static void testIsValidRegdNo() {
		String regdNos[] = {" REGD0001", "AEGD0001", 
				"RFGD0001", "REHD0001", "REGE0001", "REGDA001", "REGD0A01",
				"REGD00A1", "REGD000A"," REGD000","", null
		};
		
		/*
		for(int i = 0; i < regdNos.length-1; i++){
			p("Test case   : " + (i+1));
			p("Test Data   : " + regdNos[i]);
			p("Test Result : " + Validator.isValidRegdNo(regdNos[i]));
		}//for
		*/
		
		p("\n\nRegistered number tests : ");
		p("-------------------------------");
		int i = 0;
		for(String sRegdNo : regdNos){
			p("\nTest case   : " + (++i));
			p("Test Data   : " + sRegdNo);
			p("Test Result : " + Validator.isValidRegdNo(sRegdNo));
		}//for
	}//testIsValidRegdNo()
	
	public static void testIsValidSchoolName(){
		String greatName1 =
		"AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA"
		+ "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA"
		+ "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA"
		+ "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA"
		+ "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA";
		
		String greatName2 =
			"AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA"
			+ "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA"
			+ "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA"
			+ "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA"
			+ "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA" + "AAAAAAAAAAAAAAA";
			
		String schoolNames[] = {"HARI HARAN MIDDLE SCHOOL", "", null,
				greatName1, greatName2};
		
		p("\n\nSchool name tests : ");
		p("-------------------------------");
		int i = 0;
		for(String schoolName : schoolNames){
			p("\nTest case   : " + (++i));
			p("Test Data   : " + schoolName);
			p("Test Result : " + Validator.isValidSchoolName(schoolName));
		}//for
	}//testIsValidSchoolName()

	public static void main(String arsg[]){
		testIsValidRegdNo();
		testIsValidSchoolName();
	}//main()
	
	private static void p(String s){
		System.out.println(s);
	}
}//class
