package OOPS;
class Calculator{
	public int add(int a,int b) {
		return(a+b);
	}
	public float add(int a, float b) {
		return(a+b);
	}
	public double add(double a, double b) {
		return(a+b);
	}
}
public class MethodOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Calculator cl=new Calculator();//OBJECT OREATION
System.out.println(cl.add(5, 10));
System.out.println(cl.add(5, 10.2));
System.out.println(cl.add(5.2,8.2));

	}

}
