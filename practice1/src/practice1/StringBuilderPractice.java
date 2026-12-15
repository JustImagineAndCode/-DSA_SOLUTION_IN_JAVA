package practice1;
import java.util.*;

public class StringBuilderPractice {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// practicing stringBuilder for better understanding..
		
		String str = "my name is ankit. kya haal h bhai.";
		StringBuilder sb = new StringBuilder(str);
		
		//sb.reverse(); //.tikna si eman ym
		
		String[] split = str.trim().split("\\.",0);
		
		System.out.println(Arrays.toString(split)); // that gives output in a single line 
		
		for (String sentence : split) {
			String word = sentence.trim();
			System.out.println(word); // this loop will print sentences line by line and .trim() removes trailing spaces  
			
		}
		
		String[ ] words = word.split("\\s+");
		
		
		
	}

}
