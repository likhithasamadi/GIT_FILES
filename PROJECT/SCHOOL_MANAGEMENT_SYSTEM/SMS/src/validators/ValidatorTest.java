package test.validators;

import validators.Validator;

public class ValidatorTest {

	public static void main(String[] args) {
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
		int i = 0;
		for(String sRegdNo : regdNos){
			p("Test case   : " + (++i));
			p("Test Data   : " + sRegdNo);
			p("Test Result : " + Validator.isValidRegdNo(sRegdNo));
		}//for
	}//main()

	private static void p(String s){
		System.out.println(s);
	}
}//class
