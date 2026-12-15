

package practice1;

public class SingleNum {
	public int singleNumber(int[] nums) {
		int allXor=0;
		
		for(int val:nums) {
			allXor = allXor ^ val;
		}
		return allXor;		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = {1,1,2,3,2,4,3};
		SingleNum  sn = new SingleNum();
		
		int result = sn.singleNumber(nums);
		System.out.println(result);
	}

}
