package THREAD;
class TestThread1 extends Thread {
	public void run() {
	try {
	for(int i=400;i<=550;i++) {
		System.out.println("testThread:"+i);
		Thread.sleep(100);
	}
	}
	catch (InterruptedException ie){
        ie.printStackTrace();
    }
}
}

public class DaemonTreadDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TestThread ts=new TestThread();
		//ts.setDaemon(true);//low priority threads
		ts.start();
		try {
			for(int i=1;i<=50;i++) {
				System.out.println("Main:"+i);       
				Thread.sleep(100);
				
			}
		}
		catch (InterruptedException ie){
	        ie.printStackTrace();
	    }

	}

}
