package OOPS;
class Parent{
	public int x=25;
	class Child extends Parent{ // always create last inherited to object
		public int y=25;
		public void add() {
			int z;
			z=x+y;
			System.out.println("RESult:"+z);
		}
	}
}
public class SingleInheritenceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child c1=new Child();
		c1.add();

	}

}
