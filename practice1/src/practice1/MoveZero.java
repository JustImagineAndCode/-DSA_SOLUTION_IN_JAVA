package practice1;
import java.util.*;
public class MoveZero {
	 public void moveZeroes(int[] nums) {
	     // start with first  position  
		 
		 int insertAt = 0;
		 
			 for (int i = 0; i < nums.length; i++) {
				 if(nums[i] !=0) {
					 nums[insertAt] = nums[i];
					 insertAt++;
				 }	   
		      }
			 while(insertAt < nums.length) {
					nums[insertAt] = 0;
					 insertAt++;
				}
	 }
	 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = {0,0,5,8,6,7,0,1};
		MoveZero mz = new MoveZero();
		mz.moveZeroes(nums);
		
		System.out.println(Arrays.toString(nums));
	}

}
