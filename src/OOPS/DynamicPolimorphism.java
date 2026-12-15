package OOPS;
// it is a method overridding or methodoverring
// same method name both in pARENT AS WELL AS CHILD CLASS BUT BODY IS DIFFRENT
//================================================================================//
//example of method over ridding demo
//==================================================================================//
class Parent6{
	public void show() {
		System.out.println("i am in parent class");
	}
}
class Child6 extends Parent6{
	public void show() {
		System.out.println("i am in child class");
		super.show();// call the super class cunstructor||CALL THE SUPER CLASS METHOD WHICH IS HIDDEN IN SUBCLASS
	}
}
public class DynamicPolimorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child6 ch=new Child6();
		ch.show();
}
}
