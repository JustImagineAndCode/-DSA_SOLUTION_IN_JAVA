package practice1;
import java.util.*;


/*
 * logic 
 * a^b= b^a or a^b^c = b^a^c // order doesnot matter 
 * 
 * a^a = 0 and a^0 = 0 //rule of xor gate 
 * 
 * */

public class MissingNumbers {
   public int missingNumber(int[] nums) {
       int allXOR = 0;
       			//XOR ALL THE NUMBER FROM[0,4]
       for(int i = 0 ; i<= nums.length; i++) {
    	   allXOR = allXOR ^ i ;
       }
       // xor all the element of arr with all the range elememnt
       for(int num:nums) {
    	   allXOR = allXOR ^ num ;
       }
       // it will return the remaining number 
        return allXOR;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = {1,2,0,4};
		MissingNumbers mn = new MissingNumbers();
		int result = mn.missingNumber(nums);
		System.out.println(result);
		
	}

}
