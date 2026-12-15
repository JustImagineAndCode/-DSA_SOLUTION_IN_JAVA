package OOPS;
abstract class Shape1
{
	public abstract void area(double r);  
	
}
  class Squere1 extends Shape1
 {
	public  void area(double r) {
		System.out.println("AREA:"+(r*r));
	} 
 }
  class Round1 extends Shape1
 {
	public  void area(double r) {
		System.out.println("AREA:"+Math.PI*r*r);
	}
 }
public class DynamicBindingDEmo {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*Squere sq=new Squere();
		Round rd=new Round();
		sq.area(5.5);
		rd.area(5.5);*/
		Shape1 sp1;
		Shape1 sp2;// OBJECT REFERENCE
		Squere1 sq=new Squere1();
		Round1 rd=new Round1();
		sp1=sq;
		sp2=rd;
		sp1=sp2;//result will show the AREA of round;
		sp1.area(5.5);
		
		

	}

} 
