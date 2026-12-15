package javaFsp26;

public class MultiDArr {
public static void main (String[] args) {
	// TODO Auto-generated method stub
	   // Create a 3x5 multidimensional integer array
    int[][] arr = new int[3][5];
    
    // Initialize all elements using indexing (hard-coded values)
    // Row 0
    arr[0][0] = 1;
    arr[0][1] = 2;
    arr[0][2] = 3;
    arr[0][3] = 4;
    arr[0][4] = 5;
    
    // Row 1
    arr[1][0] = 6;
    arr[1][1] = 7;
    arr[1][2] = 8;
    arr[1][3] = 9;
    arr[1][4] = 10;
    
    // Row 2
    arr[2][0] = 11;
    arr[2][1] = 12;
    arr[2][2] = 13;
    arr[2][3] = 14;
    arr[2][4] = 15;
    
    // Display all elements
    System.out.println("3x5 Multidimensional Array:");
    for (int i = 0; i < arr.length; i++) {
        for (int j = 0; j < arr[i].length; j++) {
            System.out.print(arr[i][j] + " ");
        }
        System.out.println();  // Move to next line after each row
    }
	
	}
}

