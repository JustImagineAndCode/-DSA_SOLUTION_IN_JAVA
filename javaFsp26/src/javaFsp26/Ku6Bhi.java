package javaFsp26;

public class Ku6Bhi {
	
	 public int[] twoSum(int[] nums, int target) {

	        int left = 0;
	        int right = nums.length - 1;

	        while (left < right) {

	            int currentSum = nums[left] + nums[right];

	            if (currentSum == target) {
	                return new int[]{left, right};
	            }

	            if (currentSum < target) {
	                left++;
	            } else {
	                right--;
	            }
	        }

	        return new int[]{};
	    }
	

    public static void main(String[] args) {
    	Ku6Bhi sol = new Ku6Bhi();

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = sol.twoSum(nums, target);

        System.out.println("[" + result[0] + ", " + result[1] + "]");
    }

}

