package validators;

//This class has methods to perform all common field validations
public class CommonsValidator {
	
	public static boolean isEmpty(String s){  
		s = (s==null) ? "" : s.trim();
		if(s.length()<=0){
			return true;
		}else{
			return false;
		}//else
	}//isEmpty()
	
	public static boolean isNonEmptyOfLength(String s, int length){
		s = (s==null) ? "" : s.trim();
		if(s.length()==length){
			return true;
		}else{
			return false;
		}//else
	}//isNonEmptyOfLength()
	
	public static boolean isNonEmpty(String s){
		s = (s==null) ? "" : s.trim();
		if(s.length()>0){
			return true;
		}else{
			return false;
		}//else
	}//isEmpty()
	
	public static boolean isInteger(String s){
		s = (s==null) ? "" : s.trim();
		try{
			Integer.parseInt(s);
			return true;
		}catch(NumberFormatException nfe){
			return false;
		}//catch
	}//isInteger()
	
	public static boolean isFloat(String s){
		s = (s==null) ? "" : s.trim();
		try{
			Float.parseFloat(s);
			return true;
		}catch(NumberFormatException nfe){
			return false;
		}//catch
	}//isFloat()
	
	public static boolean isDouble(String s){
		s = (s==null) ? "" : s.trim();
		try{
			Double.parseDouble(s);
			return true;
		}catch(NumberFormatException nfe){
			return false;
		}//catch
	}//isDouble()
	
	public static int getAsInt(String s) throws NumberFormatException{
		s = (s==null) ? "" : s.trim();
		int i = 0;
		i = Integer.parseInt(s);
		return i;
	}//getAsInt()
	
	public static float getAsFloat(String s) throws NumberFormatException{
		s = (s==null) ? "" : s.trim();
		float f = 0;
		f = Float.parseFloat(s);
		return f;
	}//getAsFloat()
	
	public static double getAsDouble(String s) throws NumberFormatException{
		s = (s==null) ? "" : s.trim();
		double d = 0;
		d = Double.parseDouble(s);
		return d;
	}//getAsDouble()
	
	public static boolean hasLettersAndSpacesOnly(String s){
		if(isEmpty(s)){		
			return false;
		}//if
		for(int i = 0; i <= s.length()-1; i++){
			char ch = s.charAt(i);
			if(	!( Character.isLetter(ch) || 
				   Character.isSpaceChar(ch) ) ){
				return false;
			}//if
		}//for
		return true;
	}//hasLettersAndSpacesOnly()
	
	public static boolean hasLettersOrDigitsOnly(String s){
		if(isEmpty(s)){		
			return false;
		}//if
		
		//Every character in 's' should be a letter or digit
		for(int i = 0; i <= s.length()-1; i++){
			char ch = s.charAt(i);
			if(	!Character.isLetterOrDigit(ch)){
				return false;
			}//if
		}//for
		return true;
	}//hasLettersOrDigitsOnly()
	
	public static boolean hasLettersOrDigitsOrSpacesOnly(String s){
		if(isEmpty(s)){		
			return false;
		}//if
		
		//Every character in 's' should be a letter or digit
		for(int i = 0; i <= s.length()-1; i++){
			char ch = s.charAt(i);
			if(	(!Character.isLetterOrDigit(ch)) && (!Character.isSpaceChar(ch))){
				return false;
			}//if
		}//for
		return true;
	}//hasLettersOrDigitsOrSpacesOnly()
	
	public static boolean hasDigitsOnly(String s, int length){
		if(isEmpty(s)){		
			return false;
		}//if
		
		if(s.length()!=length){
			return false;
		}//if
		
		//Every character in 's' should be a digit
		for(int i = 0; i <= s.length()-1; i++){
			char ch = s.charAt(i);
			if(	! Character.isDigit(ch)){
				return false;
			}//if
		}//for
		return true;
	}//hasDigitsOnly()
	
	public static boolean hasDigitsOnly(String s){
		if(isEmpty(s)){		
			return false;
		}//if
		
		//Every character in 's' should be a digit
		for(int i = 0; i <= s.length()-1; i++){
			char ch = s.charAt(i);
			if(	! Character.isDigit(ch)){
				return false;
			}//if
		}//for
		return true;
	}//hasDigitsOnly()

	
}//class
