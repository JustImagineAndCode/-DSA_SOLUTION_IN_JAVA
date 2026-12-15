package OOPS;
class Parent12{
	final int x=25;// if i declare a variable as final then i neither can change the value nor overwrites
	/*       
	public void modify() {
		x=65;
	}
	*/
	//if we declare the method as final then it cant be overrindenand if i declare the class as final it cant be extendes;
	public void show() { 
		System.out.println("I AM I PATRENT CLASS");
	}
	
}
class Child12 extends Parent12{
	public void show() {
		System.out.println("I AM I CHILD CLASS");
	}
	
}

public class FinalDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
