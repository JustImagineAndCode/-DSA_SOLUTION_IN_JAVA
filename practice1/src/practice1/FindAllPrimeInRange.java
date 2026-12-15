package practice1;

public class FindAllPrimeInRange {
	public void allPrime(int L,int R) {
		for (int i = L ; i <= R ; i++) {
			int count=0;
			for (int j = 1 ; j <=i ; j++) {
				
				if(i % j == 0) {
					count++;
				}
				
			}
			if(count == 2) {
				System.out.println(i);
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int L = 10 , R = 50;
		FindAllPrimeInRange findAllPrime = new FindAllPrimeInRange();
		
				findAllPrime.allPrime(L, R);
				
	}

}
