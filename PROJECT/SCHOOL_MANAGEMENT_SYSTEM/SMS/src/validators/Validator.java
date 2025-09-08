package validators;

public class Validator {

	public static boolean isValidRegdNo(String s){
		s = (s==null) ? "" : s.trim();
		if(s.length()!=8){
			return false;
		}//if
		char regdNo[] = s.toCharArray();
		if(regdNo[0]!='R' || regdNo[1]!='E' 
			|| regdNo[2]!='G' || regdNo[3]!='D'){
			return false;
		}//if
		
		if((!Character.isDigit(regdNo[4])) 
			|| (!Character.isDigit(regdNo[5]))
			|| (!Character.isDigit(regdNo[6]))
			|| (!Character.isDigit(regdNo[7]))){
			return false;
		}//if		
		return true;		
	}//isValidRegdNo()
	
	public static boolean isValidSchoolName(String s){
		s = (s==null) ? "" : s.trim();
		
		//school name should have minimum 1 character 
		//and maximum 150 characters
		if(s.length()<=0 || s.length()>150){
			return false;
		}//if
		
		//School name should have only alphabets and embedded spaces
		return (CommonsValidator.hasLettersAndSpacesOnly(s));
	}//isValidSchoolName()
	
	public static boolean isValidStatus(String s){
		s = (s==null) ? "" : s.trim();
		
		//Status should have minimum 1 character 
		//and maximum 7 characters
		if(s.length()<=0 || s.length()>7){
			return false;
		}//if
		
		//Status should be one of - "RUNNING" or "CLOSED"
		return (s.equals("RUNNING") || s.equals("CLOSED"));
	}//isValidStatus()
	
	public static boolean isValidHno(String s){
		s = (s==null) ? "" : s.trim();
		
		//Hno should have minimum 1 character 
		//and maximum 50 characters
		if(s.length()<=0 || s.length()>50){
			return false;
		}//if
		
		//Hno should have only alphabets and or or digits and or or spaces
		return (CommonsValidator.hasLettersOrDigitsOrSpacesOnly(s));
	}//isValidHno()
	
	public static boolean isValidStreet(String s){
		//Street has same validations as house number
		return (isValidHno(s));
	}//isValidStreet()
	
	public static boolean isValidArea(String s){
		s = (s==null) ? "" : s.trim();
		
		//Area name should have minimum 1 character 
		//and maximum 50 characters
		if(s.length()<=0 || s.length()>50){
			return false;
		}//if
		
		//Area name should have only alphabets and embedded spaces
		return (CommonsValidator.hasLettersAndSpacesOnly(s));
	}//isValidArea()
	
	public static boolean isValidCity(String s){
		//City has same validations as Area
		return isValidArea(s);
	}//isValidSchoolName()
	
	public static boolean isValidPinCode(String s){
		s = (s==null) ? "" : s.trim();
		return CommonsValidator.hasDigitsOnly(s, 6);
	}//isValidPinCode()
	
	public static boolean isValidPhoneNo(String s, int length){
		s = (s==null) ? "" : s.trim();
		boolean flag = CommonsValidator.isNonEmptyOfLength(s, 13);
		if(!flag){
			return false;
		}//if
		
		//Phone number should start with a '+'
		if(!s.startsWith("+")){
			return false;
		}//if
		
		s = s.substring(1, s.length());
		return CommonsValidator.hasDigitsOnly(s);
	}//isValidPhoneNo()
	
}//class
