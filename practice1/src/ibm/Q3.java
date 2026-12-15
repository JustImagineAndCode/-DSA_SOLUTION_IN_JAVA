package ibm;

public class Q3 {
	public String convertWord(String word) {
		// word = "cheese" output : "eesechay"
		int vowelAt = -1;
		
		
		for(int i = 0 ; i < word.length() ; i++) {
			
			char ch = Character.toLowerCase(word.charAt(i));
			
			// checking whether  the character is vowel or not
			if(ch == 'a' || ch == 'e'||ch == 'i'|| ch == 'o'||ch == 'u' ) {
				vowelAt =i ;
				break; // stop at the 1st vowel
			}
		}
		
			// if no vowel found return original string
			if(vowelAt == -1) {
				return word;
			}
			// finding character before the 1st element;
			String consonent = word.substring(0,vowelAt);
			
			String remaining = word.substring(vowelAt);
			
			// moving all consonant from the starting and adding to the last  
			String result = remaining + consonent ;
			
			  //adding ay
			
			 result = result + "ay";

		return result;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String word = "cheese";
		Q3 rs = new Q3();
		
		String result = rs.convertWord(word);
		
		System.out.println("original String : " + word);
		System.out.println("Converted String : " + result);
		
		
	}

}
