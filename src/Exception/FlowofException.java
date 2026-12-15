package Exception;
class TestException{
	public int x=22;
	public int y=25;
	public void test() {
		try {
			System.out.println("x:"+x);
			int z=x/y;
			System.out.println("z:"+z);
			System.out.println("inside try");
			
		}
		catch(NullPointerException ne) {
			ne.printStackTrace();
		}
		
	}
}
public class FlowofException {

}
