package OOPS;
class Percel{
	class Destination{
		public void desti(String loc) {
			System.out.println("LOCATION:"+loc);
		}
	}
	class Contents{
		public void weight(double w) {
			System.out.println("WEIGHT:"+w);
		}
	}
}

public class NestedDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Percel p1=new Percel();
		Percel.Destination d1=p1.new Destination();
		Percel.Contents c1=p1.new Contents();
		d1.desti("Mumbai");
        c1.weight(25.5);
	}

}
