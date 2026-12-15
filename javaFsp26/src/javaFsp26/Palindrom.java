package javaFsp26;

public class Palindrom {
	 public static boolean isPalindrome(String s) {
	        int start = 0;
	        int end = s.length() - 1;

	        while (start < end) {

	            // Skip non-alphanumeric characters from start
	            if (!Character.isLetterOrDigit(s.charAt(start))) {
	                start++;
	            }
	            // Skip non-alphanumeric characters from end
	            else if (!Character.isLetterOrDigit(s.charAt(end))) {
	                end--;
	            }
	            // Compare characters
	            else {
	                if (Character.toLowerCase(s.charAt(start)) != 
	                    Character.toLowerCase(s.charAt(end))) {
	                    return false;
	                }
	                start++;
	                end--;
	            }
	        }
	        return true;
	    }

	    public static void main(String[] args) {
	        String str = "A man, a plan, a canal: Panama";
	        System.out.println(isPalindrome(str)); // Output: true
	    }

}

