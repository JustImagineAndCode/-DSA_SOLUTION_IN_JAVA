package OOPS;
class Cake{
	public Cake()
	{
	System.out.println("happy birthday");
}
	public Cake(String msg, String shape) 
	{
		System.out.println(msg);
		System.out.println(shape);
	}
	public Cake(String msg, String shape,double price) 
	{
		System.out.println(msg);
		System.out.println(shape);
		System.out.println(price);
	}
}	
public class CunstructorOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Cake c1=new Cake();
Cake c2=new Cake("hii its ankit","Round");
Cake c3=new Cake("hii its samir","Triangle",500.00);
	}

}
