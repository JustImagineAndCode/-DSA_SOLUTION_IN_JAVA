package practice1;
import java.util.HashSet;
import java.util.Set;

public class ContainDuplicats {
	public boolean containsDuplicate(int[] nums) {
       Set<Integer> hs = new HashSet<Integer>();
       
       for (int element : nums) {
    	   
    	   if(hs.contains(element)) return true;
    	   
    	   hs.add(element);
       }
       return false;
        
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = {1, 2, 3, 1};
		ContainDuplicats obj = new ContainDuplicats();
		
		boolean result = obj.containsDuplicate(nums);
		
		System.out.println(result);

        
	}

}


