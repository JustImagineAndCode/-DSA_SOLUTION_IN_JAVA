package practice1;

public class ReverseString {

	public boolean pelindrom(int x) {
			int rev = 0;
			int original = x;
			
		while(x > 0) {
			int lastDigit = x % 10;
			rev= rev * 10 + lastDigit;
			x = x / 10;
		}
		if(rev == original) {
			return true ;
		}else {
			return false;
		}
		
	}
	
	public static void main( String[] args) {
		int x= 121;
		ReverseString rev = new ReverseString();
		rev.pelindrom(x);
		
	}
}
