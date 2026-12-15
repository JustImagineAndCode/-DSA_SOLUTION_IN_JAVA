package THREAD;
class FirstThread extends Thread{
    public void run(){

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

class SecondThread extends Thread{
    public void run(){
        try{
            for (int i = 21; i < 40; i++) {
                System.out.println("THREAD    2: " + i);
                Thread.sleep(100);
            }
        }
        catch (InterruptedException ie){
            ie.printStackTrace();
        }
    }
}

public class ThreadDemo {
    public static void main(String[] args) {

        FirstThread t1 = new FirstThread(); //ready stage
        SecondThread t2 = new SecondThread(); //ready stage

        t1.start();
        t2.start();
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