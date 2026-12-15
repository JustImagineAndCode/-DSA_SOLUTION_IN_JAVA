package javaFsp;
import java.lang.Object
class Furniture{
	private double lengh=100.00;
	private double width =200.00;
	private double height=300.00;
	public void volume() 
	{
		double vol;
		vol=lengh*width*height;
		System.out.println("VOLUME:"+vol);
	}
}

class customer{
	
		public void display() {
		
		System.out.println("details:"+cid);
		System.out.println("details:"+cname);
		System.out.println("details:"+phoneNo);
	}
}

public class Encaptulation_Demo {
	public static void main(String[] args) {
		//System.out.println("HELLO WORLD!");
Furniture chair=new Furniture();
// |        |     |          |
//class    obj  operator   constructur
chair.volume();// encaptution method
		
		}
}
