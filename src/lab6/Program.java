package lab6;

public class Program {

	public static void main(String[] args) {
     Account account = new Account (123,100,"Leo");
     
     try {
    	 account.withdrawal(110);
    	 System.out.println(account.getDetails());
}    
    catch (IllegalArgumentException e) {
	System.out.println("Error: "+ e.getMessage());
}
    finally {
    	account.close();
    }
     
	}

}
