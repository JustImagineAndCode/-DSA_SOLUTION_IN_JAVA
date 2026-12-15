package javaFsp26;

public class Bitmanipulation {
	
	  public static int singleElement(int[] arr) {
          int result = 0;

          for(int num : arr) {
              result ^= num;
          }

          return result;
      }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    int[] arr = {2, 3, 5, 4, 5, 3, 4};
        System.out.println("Single element is: " + singleElement(arr));

	}

}


