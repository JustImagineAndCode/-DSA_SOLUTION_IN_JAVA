package p1;

class Test{
	public int x=25;
	private int y=30;
	protected int z=60;
	int d=45;
	public void show_x() {
		System.out.println("x: "+x);
	}
	private void show_y() {
		System.out.println("Y: "+y);
	}
	protected void show_z() {
		System.out.println("Z: "+z);
	}
	void show_d() {//default modifier
		System.out.println("D: "+d);
	}
}
public class AccessSpecifier extends Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
AccessSpecifier s1=new AccessSpecifier();
s1.show_x();
s1.show_z();
//s1.show_y();
s1.show_d();
	}

}
