package Assignment4Q1;

 /* For Account class
Implement deposit and withdraw methods
Identify possible exceptions and create Customer exception classes for the same
Display meaningful error messages. */
 
public class Account {
	protected int accNo;
	protected String name;
	public double balance;
	private static int counter=0;

	public Account(String name) {
		this.accNo=++counter;
		this.name=name;
		this.balance=0;
		
	}

	public void deposit(double amount) throws BankingException {
			validateAmount(amount);
			balance =balance+amount;
		 }

	public void withdraw(double amount) throws InsufficientBalanceException {
	        
		if (balance-amount>=0) 	
			{
	            balance =balance-amount;
	        } 
		else {
	        	throw new InsufficientBalanceException("Insufficient Balance..Can't Withdraw");
	            
	        }
	    }

	public void validateAmount(double amount) throws BankingException {
	    	if (amount < 0) {
	            throw new NegativeAmountException("Deposit Amount cannot be negative");
	        }
	        if (amount == 0) {
	            throw new ZeroAmountException("Deposit Amount cannot be zero");
	        }
	        if (amount > 50000) {
	            throw new ExcessiveAmountException("We Can deposit till ₹50000 only");
	        }
	    }

	public void displayDetails() {
	        System.out.println("Account No: " + accNo + ", Name: " + name + ", Balance: " + balance);
	    }
	    
}
