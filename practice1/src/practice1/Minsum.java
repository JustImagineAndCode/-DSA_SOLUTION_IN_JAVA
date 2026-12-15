package practice1;

import java.util.*;

public class Minsum {

    public static int minimumSum(int N, int[] A, int[] B) {

        // Write your code here
    	Arrays.sort(A);
    	Arrays.sort(B);
        int sum = 0;
        
    	for(int i = 0 ; i < N; i++ ) {
    		 sum += A[i] * B[N - 1 - i ];
    	}


        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int[] A = new int[N];
        int[] B = new int[N];

        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();
        }

        for (int i = 0; i < N; i++) {
            B[i] = sc.nextInt();
        }

        int result = minimumSum(N, A, B);

        System.out.println(result);

        sc.close();
    }
}
