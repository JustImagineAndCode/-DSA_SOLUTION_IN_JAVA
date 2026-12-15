package Exception;
class Account{
public String acc="100";
public void checkAccount(String acc) {
	if(this.acc.equals(acc)) {
	System.out.println("Account exits:");}
	else 
	{
		Assignment ae=new Assignment();
		throw ae;
	}
	
}
 catch(Assignment ae) {
	ae.printStackTrace();
	System.out.println(ae.getMessage());
}
}

public class CustomEcxception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account at=new Account();
		at.checkAccount("200");

	}

}
