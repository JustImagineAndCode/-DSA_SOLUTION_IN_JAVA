package OOPS;//
//===========================================================
//THIS DEMO
//=============================================================
class Product{
	public String pid;
	public String pname;
	public int pqty;
	public double price;
	public String sdt;
	public   Product(String pid,String pname,int pqty,double price) {
		this.pid=pid;
		this.pname=pname;
		this.pqty=pqty;
		this.price=price;
		
	}
	 public void viewProduct(){
	       /* System.out.println("Product ID: " + pid);
	        System.out.println("Product Name: " + pname);
	        System.out.println("Product Quantity: " + pqty);
	        System.out.println("Product Price: " + price);        
	        */
	        System.out.println("Product ID: " + this.pid);
	        System.out.println("Product Name: " + this.pname);
	        System.out.println("Product Quantity: " + this.pqty);
	        System.out.println("Product Price: " + this.price);
	    }
	public void salesorder() {
		double total = 0.0;
	    total = this.pqty*this.price;
	    this.viewProduct();
	    this.sdt = "17/04/2025";
	    System.out.println("Sales Date: " + this.sdt);
	    System.out.println("Total: " + total);
		
	}
	
}

public class Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Product p=new Product("P1","TV",5,25000.00)	;
		//p.viewProduct();
		//p.viewProduct();
		p.salesorder();
			
		

	}

}
