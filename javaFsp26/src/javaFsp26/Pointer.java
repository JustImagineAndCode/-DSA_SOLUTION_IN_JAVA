package javaFsp26;

public class Pointer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		   int[] arr = {1, 1, 2, 2, 3};

	        System.out.println("Elements without duplicates:");

	        for (int i = 0; i < arr.length; i++) {

	            int count = 0;

	            for (int j = 0; j < i; j++) {
	                if (arr[i] == arr[j]) {
	                    count++;
	                }
	            }

	            if (count == 0) {
	                System.out.print(arr[i] + " ");
	            }
	        }

	}

}


