package THREAD;
class FirstThreads extends Thread{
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

class SecondThreads extends Thread{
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


public class RunDemo {
	public static void main(String[] args) {
		FirstThreads ft=new FirstThreads();
		SecondThreads sd=new SecondThreads();
		ft.run();
		sd.run();
		
		
		
	}

}
