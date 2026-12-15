package practice1;

import java.util.*;


public class FindHcf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		
		int a = scanner.nextInt();
		int b = scanner.nextInt();
		int temp = 0;
		
		for (int i = 1 ; i < a ; i++) { 
			if(a % i == 0 && b % i == 0) {
				temp = i;
			}
		}
		System.out.println(temp);

	}

}
