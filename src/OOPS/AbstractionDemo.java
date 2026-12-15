package OOPS;
abstract class Shape
{
	public abstract void area(double r);  
	
}
  class Squere extends Shape
 {
	public  void area(double r) {
		System.out.println("AREA:"+(r*r));
	} 
 }
  class Round extends Shape
 {
	public  void area(double r) {
		System.out.println("AREA:"+Math.PI*r*r);
	}
 }
public class AbstractionDemo {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Squere sq=new Squere();
		Round rd=new Round();
		sq.area(5.5);
		rd.area(5.5);
		

	}

} 
