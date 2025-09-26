package Assignment4Q1;

public class BankDemo {
	
	public static void main(String[] args) {
		
		Account account1 = new Account("Charlie");
		
		try {
			account1.deposit(8000);
			account1.deposit(600000);
			
		} catch( BankingException e) {
			System.out.println(e.getMessage());
		}  


		try{
			account1.deposit(-10);
		}
		catch(BankingException e)
		{
			System.out.println(e.getMessage());
		}


		try {
			account1.deposit(0);
		}
		
		catch(BankingException e)
		{
			System.out.println(e.getMessage());
		}


		try{
			account1.withdraw(160);
			account1.withdraw(18000);
			}
		catch(InsufficientBalanceException e) {
			  System.out.println(e.getMessage());
		
	  } 


	  finally {                                     // finally block always executes, whether exception occurred or not.
		  account1.displayDetails();
	  }
	  
	}
		
}
