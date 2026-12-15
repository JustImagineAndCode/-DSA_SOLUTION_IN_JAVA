package THREAD;
class Fthread extends Thread{
	public void run() 
	{
		
		for(int i=1;i<=100;i++) 
		{
			System.out.println("THREAD1:"+i);
			//Thrad.sleep(100);
		}
	}
}
class Sthread extends Thread{
	public void run() 
	{
		
		for(int i=101;i<=200;i++) 
		{
			System.out.println("THREAD2:"+i);
			//Thrad.sleep(100);
		}
	}
}

public class ThreadSchedulingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Fthread ft=new Fthread();
		Sthread sd=new Sthread();
		ft.setPriority(10);
		sd.setPriority(1);
		ft.start();
		sd.start();
		

	}

}
