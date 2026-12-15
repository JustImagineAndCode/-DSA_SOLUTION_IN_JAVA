package javaFsp26;

public class ReversalOfString {
	public static void main(String[] args) {

	     char[] s = {'h', 'e', 'l', 'l', 'o'};

	     int i = 0;
	     int j = s.length - 1;

	     // Two Pointer Approach
	     while (i < j) {

	         char temp = s[i];
	         s[i] = s[j];
	         s[j] = temp;

	         i++;
	         j--;
	     }

	     // Print Reversed String
	     System.out.print("Reversed String: ");

	     for (char ch : s) {
	         System.out.print(ch);
	     }
	 }
}


