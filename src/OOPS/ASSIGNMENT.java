package OOPS;
class Company{
	public String compnm="CTs";
	public String location="kolkata";
	public void display() {
		System.out.println("compayName:"+compnm);
		System.out.println("loczation:"+location);
	}
}
class Job extends Company{
	public String tech;
	public String city;
	public String enddt;
	public double exp;
	public void offer(String tech,double exp) {
		
	}
public void offer(String tech,double exp, String city) {
		
	}
public void offer(String tech,double exp,String city,String enddt) {
	
}
class Candidate{
	public String candnm;
	public String email;
	public String phone;
	public String tech;
	public void Candidate(String candnm,String email,String phone,String tech) {
		this.candnm=candnm;
		this.email=email;
		this.phone=phone;
		this.tech=tech;
		
	}
	public void show() {
		
	}
}
	
}
public class ASSIGNMENT {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}/////incomplete
