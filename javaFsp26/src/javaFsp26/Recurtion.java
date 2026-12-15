package javaFsp26;

public class Recurtion {
	
		public static int fibbonacci (int n) {
			 if (n ==0||n==1 ) return n;
			 return fibbonacci(n-1)+ fibbonacci (n-2);
		}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println(fibbonacci(7));
  
	}

}
