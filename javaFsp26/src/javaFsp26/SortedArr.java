package javaFsp26;

public class SortedArr {
	  public static boolean isSorted(int[] arr, int index) {
	        // Base case: if we reached last element
	        if (index == arr.length - 1) {
	            return true;
	        }

	        // If current element is greater than next → not sorted
	        if (arr[index] > arr[index + 1]) {
	            return false;
	        }

	        // Recursive call for next index
	        return isSorted(arr, index + 1);
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	     int[] arr1 = {1, 2, 3, 4, 5};
	        int[] arr2 = {1, 2, 3, 6, 5};
	        int[] arr3 = {7};

	        System.out.println(isSorted(arr1, 0)); // true
	        System.out.println(isSorted(arr2, 0)); // false
	        System.out.println(isSorted(arr3, 0)); // true

	}

}

