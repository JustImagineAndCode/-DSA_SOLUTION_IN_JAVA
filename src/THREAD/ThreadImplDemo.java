package THREAD;
class FstThread implements Runnable{
	@Override
	public void run() {
		 try{
	            for (int i = 1; i < 20; i++) {
	                System.out.println("THREAD 1: " + i);
	                Thread.sleep(100);
	            }
	        }
	        catch (InterruptedException ie){
	            ie.printStackTrace();
	        }
	    }
	}
class SndThread implements Runnable{
	@Override
	public void run() {
		try{
            for (int i = 21; i < 40; i++) {
                System.out.println("THREAD 2: " + i);
                Thread.sleep(100);
            }
        }
        catch (InterruptedException ie){
            ie.printStackTrace();
        }
	}
}
	


public class ThreadImplDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//FstThread fs=new FstThread();
		//SndThread sd=new SndThread();
		// fs.start();
		//sd.start();
		Thread th1=new Thread(new FstThread());
		Thread th2=new Thread(new SndThread());
		th1.start();
		th2.start();
		try
        {
        	for(int i=176;i<=225;i++) {
        		System.out.println("Main:"+i);
        		Thread.sleep(100);
        	}
        }
        catch (InterruptedException ie){
            ie.printStackTrace();
        }

	}

}
