package javaFsp26;

public class ArrTravSum {
    // Function to find maximum subarray sum using Kadane's Algorithm
	 public static int maxSubArray(int[] nums) {

	        int currentSum = nums[0];
	        int maxSum = nums[0];

	        for (int i = 1; i < nums.length; i++) {

	            // Choose maximum between current element
	            // or extending previous subarray
	            currentSum = Math.max(nums[i], currentSum + nums[i]);

	            // Update maximum sum found so far
	            maxSum = Math.max(maxSum, currentSum);
	        }

	        return maxSum;
	    }

	 
public static void main (String[] args) {
	 
	 int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

     int result = maxSubArray(nums);

     System.out.println("Maximum Subarray Sum = " + result);
	
}
}


