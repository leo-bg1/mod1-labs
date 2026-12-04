package lab6;

public class Account {
      private int id;
      private double balance;
      private String owner;

public Account(int id, double balance, String owner) {
	this.id = id;
	this.balance = balance;
	this.owner = owner;
}
public void withdrawal(double amount) {
	balance = balance - amount;
	if (balance < 0) {
		throw new IllegalArgumentException("Withdrawal would make the balance negative");
		
	}
}
public void deposit (double amount) {
	balance = balance + amount;
}
public void close() {
	System.out.println("Account:" + id + " is closed" );
}
public String getDetails() {
	return "Account: " + id 
			+ ", Owner: " + owner 
            + ", Balance £" + balance;
			
}

}