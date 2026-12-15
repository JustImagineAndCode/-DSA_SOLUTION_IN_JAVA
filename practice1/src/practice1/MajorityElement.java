package practice1;

public class MajorityElement {

	 public int majorityElement(int[] nums) {
	        int candidate = nums[0];
	        int count =0 ;
	        for (int i : nums) {
	        	if(nums[i] == candidate) {
	        		count++;
	        	}else {
	        		count--;
	        		if(count == 0) {
	        			candidate = i;
	        			count++;
	        		}
	        	}
	        }
	                
		 return candidate;
	    }
	 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = {1,2,2,2,3,1,1,1};
		
		MajorityElement mj = new MajorityElement();
		
		int result = mj.majorityElement(nums);	
		
		System.out.println(result);
		
	}

}
