package javaFsp26;

public class ReverseString {
	
	public static String reverseWords(String str) {

        str = " " + str;

        String rev = "", rev1 = "", nstr = "";

        
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            rev = ch + rev;
        }

        
        for (int i = 0; i < rev.length(); i++) {

            char ch1 = rev.charAt(i);

            if (ch1 != ' ') {
                rev1 = ch1 + rev1;
            } else {
                nstr = nstr + rev1 + " ";
                rev1 = "";
            }
        }

        return nstr;
    }

    public static void main(String[] args) {

        String str = "the sky is blue";

        String result = reverseWords(str);

        System.out.println(result);
    }

}


