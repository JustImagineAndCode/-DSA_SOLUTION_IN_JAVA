package ibm;

import java.util.*;
 class Quetion1 {
//	 consider a string s , that is a series of character ,
//	 each followed by is frequency as an integer . the string is  
//	 not compressed string with consist of one instance of each 
//	 character in alphabetical order 
//	 followed by the total count of that character within the string.
	 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		String s = "a2b5c1a5b2c1";
		
//		Map<Character, Integer> charFreq = new HashMap<Character, Integer>();
//		
//		for(int i = 0 ; i < s.length(); i+=2) {
//			char ch = s.charAt(i);
//			int freq = s.charAt(i + 1) - '0'; // as s.charAt return '2' but when we substract - '0' it will return 2
//			
//			charFreq.put(ch, charFreq.getOrDefault(ch, 0) + freq);
//			
//		}
//		
//		System.out.println(charFreq);
		
		 String s = "a2b5c1a5b2c1";
	        int[] a = new int[255];

	        for (int i = 0; i < s.length(); i += 2) {
	            a[s.charAt(i)] += s.charAt(i + 1) - '0';
	        }

	        StringBuilder ans = new StringBuilder();

	        for (int i = 0; i < 255; i++) {
	            if (a[i] != 0) {
	                ans.append((char) i);
	                ans.append(a[i]);
	            }
	        }

	        System.out.println(ans);
	       
	}

}
