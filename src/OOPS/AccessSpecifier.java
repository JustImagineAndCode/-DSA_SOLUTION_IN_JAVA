package OOPS;
class Test{
	public int x=25;
	private int y=30;
	protected int z=60;
	int d=45;
	public void show_x() {
		System.out.println(x);
	}
	private void show_y() {
		System.out.println(y);
	}
	protected void show_z() {
		System.out.println(z);
	}
	void show_d() {//default modifier
		System.out.println(d);
	}
}
public class AccessSpecifier {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Test s1=new Test();
s1.show_x();
s1.show_z();
//s1.show_y();
	}

}
