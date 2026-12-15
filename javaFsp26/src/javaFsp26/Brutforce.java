package javaFsp26;

public class Brutforce {

	  public static int[] twoSum(int[] nums, int target) {

	        int n = nums.length;

	        // Check every possible pair
	        for (int i = 0; i < n; i++) {

	            for (int j = i + 1; j < n; j++) {

	                int currentSum = nums[i] + nums[j];

	                // If pair sum equals target
	                if (currentSum == target) {
	                    return new int[]{i, j};
	                }
	            }
	        }

	        // If no pair found
	        return new int[]{};
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  int[] nums = {2, 7, 11, 15};
	        int target = 9;

	        int[] result = twoSum(nums, target);

	        System.out.println("Indices: " + Arrays.toString(result));
	}

}
