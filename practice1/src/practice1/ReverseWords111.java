package practice1;
// leetcode 551
public class ReverseWords111 {
	 public String reverseWords(String s) {
	     char[] arr = s.toCharArray();
	     int left = 0;
	     int right = 0;
	     while (right < arr.length) {
	    	 //if we find the " "{ space } reverse the word ;;
	    	 if(arr[right] == ' ') {
	    		 reverse(arr, left, right-1);
	    		 left = right + 1;
	    		 }
	    	 right++;
	     }
	     
	         // This reverses the last word: "ankit"
	     reverse(arr, left, arr.length - 1);
	     
		 return new String(arr); 
	    }
	 public static void reverse(char[] arr , int left , int right) {
		 
		 while (left < right) {
			 //  left position vlaue lost na ho jaye issi liye isse pahle temp m save krna padte h 
			 //then isko swap krna padta h..
			 char temp = arr[left];
			 arr[left++] = arr[right];
			 arr[right--] = temp;
			
		 }
	 }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "my name is ankit";
		ReverseWords111 rw = new ReverseWords111();
		String result = rw.reverseWords(s);
		
		System.out.println(result);
	}

}
