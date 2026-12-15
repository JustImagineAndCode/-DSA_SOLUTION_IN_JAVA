package THREAD;
class Account{
	double balance=15000.00;
	
	public synchronized void debit(double amount) {
		for(int i=1;i<=50;i++) {
			try {
				System.out.println("debit"+i);
				Thread.sleep(100);
			}
			catch(InterruptedException ie) {
				ie.printStackTrace();
			}
		}
		this.balance=this.balance-amount;
		System.out.println("after Debited:"+this.balance);
	}
	public synchronized void credit(double amount) {
		this.balance=this.balance+amount;
		System.out.println("after credit:"+this.balance);
	}
}
class Customer1 extends Thread{
	Account acc;
	public Customer1(Account acc) {
		this.acc=acc;
		
	}
	public void run() {
		acc.debit(9000.00);
	}
}
class Customer2 extends Thread{
	Account acc;
	public Customer2(Account acc) {
		this.acc=acc;
		
	}
	public void run() {
		acc.debit(7000.00);
	}
}
class Customer3 extends Thread{
	Account acc;
	public Customer3(Account acc) {
		this.acc=acc;
		
	}
	public void run() {
		acc.credit(5000.00);
	}
}
public class SynchronizationDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account acc=new Account();
		Customer1 c1=new Customer1(acc);
		Customer2 c2=new Customer2(acc);
		Customer3 c3=new Customer3(acc);
		c1.start();
		c2.start();
		c3.start();
	}	

}
