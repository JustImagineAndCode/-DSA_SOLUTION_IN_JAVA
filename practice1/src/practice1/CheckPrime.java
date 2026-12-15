package practice1;

import java.util.Scanner;

public class CheckPrime {
	public boolean checkPrime (int n) {
		
		int count = 0;
		////1st approach 
//		for (int i = 1 ; i <=n ; i++) {
//			if(n % i == 0) {
//				count = count+1;
//			}
//			
//		}
//		System.out.println("count:" + count);
//		if(count == 2) {
//			return true ;
//		}
//		
//		return false;
		
		//optimal approach
		
		for(int i = 1 ; i <= Math.sqrt(n) ; i++) {
			  if(n % i ==0) {
				  count++;
				  
				  if(n / i != i) {
					  count++;
				  }
			  }
		}
		if(count == 2) {
			return true ;
		}
		
		return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		int n = scanner.nextInt();
		CheckPrime pn = new CheckPrime();
		 boolean isPrime = pn.checkPrime(n);
		 
		 System.out.println(isPrime);
		
	}

}
