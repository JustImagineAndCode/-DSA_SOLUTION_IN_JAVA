package OOPS;
import java.util.Scanner;

public class ConsolInputOutput {
	
public static void main(String[] args) {
	System.out.println("ENTER YOUR NAME :");
	Scanner sc=new Scanner(System.in);
	String name=sc.next();
	System.out.println("NAME:"+name);
	System.out.println("ENTER our age");
	int age=sc.nextInt();
	System.out.println("YOUR AGE:"+age);
	
}

}
