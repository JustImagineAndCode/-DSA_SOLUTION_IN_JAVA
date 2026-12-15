package ibm;
//extract Number from a String and transform them 
//example input : ab12cd1000ef45
//output: 12 10 45
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Q4 {
	//function to extract number and transform them 
	public static String extractNum(String s) {
		
		//find every consecutive sequence of digits in string 
		
		Matcher matcher = Pattern.compile("\\d+").matcher(s);
		
		StringBuilder result = new StringBuilder();
		
		while(matcher.find()) {
			String number = matcher.group();
			
			//checking if the  number ends with three or more zeros , 
			//remove its last two digits
			
			if(number.endsWith("000")) {
				number = number.substring(0 ,number.length() - 2 );
			}
			
			//add a space between cunsecutive output  number 
			
			if(result.length() > 0) {
				result.append(" ");
			}
			
			//add the transformed number to the result 
			
			result.append(number);
			
		}
		
		// return -1 if no digit is found 
		
		if(result.length() == 0){
			return "-1";
		}
		
		return result.toString();
	}
	public static void main(String[] args) {
		String s = "ab12cd1000ef45";
		System.out.println(extractNum(s));
		
	}
}
