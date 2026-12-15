package practice1;
// leetcode 151
public class ReverseWords {
	 public String reverseWords(String s) {
	        char[] arr = s.toCharArray();
	        int left = 0;
	        int right = arr.length-1;//always in range 
	        
	    

	        while (left < right) {
	        	char temp = arr[left];
	        	arr[left] = arr[right];
	        	arr[right] = temp;
	        	left++;
	        	right--;
	        	
	        }
	        int i = 0; // pointing to the 0index of arr.
	        int j = 0;
	        while(j < arr.length ) {
	        	if(arr[j] == ' ') {
	        		reverse(arr,i,j-1);
	        		i = j+1;
	        	}
	        	j++;
	        	
	        }
	        reverse(arr,i,j-1);
	        return new String(arr); 
	        
	    }
	 public static void reverse(char[] arr , int left , int right) {
		 while ( left < right) {
			 char temp = arr[left];
			  arr[left] = arr[right];
			  arr[right] = temp;
			  left++;
			  right--;
		 }
	 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
				String s = "my name is ankit";
				ReverseWords rw = new ReverseWords();
				String result = rw.reverseWords(s);
				
				System.out.println(result);
	}

}
