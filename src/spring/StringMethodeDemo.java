package spring;

public class StringMethodeDemo {
	public static void main(String[] args) {
		String s="";
		System.out.println(s.isEmpty());
		String s1="bokachoda";
		System.out.println(s1.replace('c','d'));
		String s2="bokachoda hai tu";
		System.out.println(s2);
		System.out.println(s2.trim());
		String s3= "test";
		System.out.println(s3.indexOf("t"));
		System.out.println(s3.lastIndexOf("t"));
		String s4="Kolkata";
		System.out.println(s4.substring(5,8));
		System.out.println(s4.charAt(3));
		String msg="HEllow world";
		String[] arr=msg.split(",");
		for(String m:arr) {
			System.out.println(m);
		}
		
		}

}


