package Exceptions;

class Calculator{
    int x = 25;
    int y = 0;


    public void result(){
        try{

        int z;
        z = x/y; // runtime error
        System.out.println("result is: " + z);
        }
        catch (ArithmeticException ae){
            ae.printStackTrace(); // it gives the exception in the 
            System.out.println(ae);


        }
        catch (Exception ex){
            ex.printStackTrace();
        }

        //since we already mentioned the parent Exception thus the child after the parent gives error
    }

    public void show(){
        System.out.println("x: " + x);
    }
}

public class UncheckedExceptionDemo {
    public static void main(String[] args) {
        Calculator cl = new Calculator();
        cl.result();
        cl.show();
    }
}