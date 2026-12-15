package practice1;
import java.util.*;

public class ValidAnagram 
{

	public static boolean isAnagram(String s, String t) 
	{
	       
	    	
		if(s.length() != t.length()) 
		{
			return false;
		}
		
		int [] arr = new int[26];
		
		for(int i = 0 ; i < s.length(); i++)
		{
			arr[s.charAt(i) - 'a']++;
			
			
		}
		
		for(int i = 0 ; i < t.length(); i++) 
		{
			arr[t.charAt(i) - 'a']--;
			
		}
		
		 for (int i = 0; i < 26; i++) {
	            if (arr[i] != 0) {
	                return false;
	            }
	        }
		
		
	        
	      /*  char [] a = s.toCharArray();
	        char [] b = t.toCharArray();
	        
	        if(a.length != b.length) {
	        	return false;
	        }
	        
	    //srorting s
	     for( int i =0 ; i < a.length ; i++)
	        {
	         for (int j = i+1 ; j < a.length ; j++){
	                if(a[i] > a[j]){
	                      char temp = a[i];
	                     a[i] = a[j];
	                      a[j] = temp;
	                    }

	                }
	            }

	        
	        // sorting t

	         for( int i = 0 ; i < b.length ; i++)
	         {
	           for (int j = i+1 ; j < b.length ; j++)
	            {
	                if(b[i] > b[j])
	                 {
	                      char temp = b[i];
	                     b[i] = b[j];
	                      b[j] = temp;
	                 }

	            }
	          }
	         
	         // comparing the char
	         for (int i = 0 ; i < a.length ; i++) {
	        	 if(a[i] != b[i]) {
	        		 return false;
	        	 }
	        	 
	         }
	         */
	         return true;
	    }
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "ankit";
		String t = "kitan";
		
		 boolean check = isAnagram(s,t);
		 System.out.println(check);
		
	}

}
