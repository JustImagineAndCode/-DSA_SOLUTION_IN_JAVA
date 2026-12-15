package OOPS;
class Student{
	public int roll=1;
	public String sname="Ankit nonia";
	public void show() {
		System.out.println(roll);
		System.out.println(sname);

	}
	
}
class Exam extends Student{
	public String sub1="PHYS";
	public String sub2="CHEM";
	public String sub3="MATH";
	public void displays() {
		System.out.println(sub1);
		System.out.println(sub2);
		System.out.println(sub3);
	}
	public int score(int p,int c,int m)
	{
		return(p+c+m);
	}
}
class Sem extends Exam{
	public String sem="IVth";
	public String year="2nd";
	public void details() {
		System.out.println(sem);
		System.out.println(year);
	}

}
public class SingleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Sem s1=new Sem();
		int total=s1.score(10,50,30);
		System.out.println("RESULT:"+total); 

	}

}
