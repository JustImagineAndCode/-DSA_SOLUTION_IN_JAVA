package ibm;



public class Q2 {
	public  String validLicencePlate(String plate) {
		plate = plate.toUpperCase();
		
		
		
		if(plate.matches(".*[^A-Z0-9].*")) { // if any character other than A-z0-9 is invalid string 
			return "invalid1";
		}
		//check the length of string must be in btw  2-10 
		if(plate.length() < 2 || plate.length() > 10) {
			return "invalid2";
		}
		 // check atleast one digit exists in string 
		if(!plate.matches(".*\\d.*")) {
			return "invalid3";
		}
		
		StringBuilder result = new StringBuilder();
		
		for(int i = 0 ; i < plate.length(); i+=3) {
			if(i > 0) {
				result.append("-");
			}
			//appending remaining group of 3 character to the result 
			result.append(plate.substring(i , Math.min(i+3,plate.length() )));
			
			
		}
		
		
		
		return result.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String plate = "lmjhc254hh";
		Q2 validPlate = new Q2();
		System.out.println(validPlate.validLicencePlate(plate)); 
		
		
		
	}

}
