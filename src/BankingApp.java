	class BankAccount{
	private double balance;
	
	public void setBalance(double amount) {
		if(amount > 0) {
			balance = amount;
		}
	}
	
	public double getBalance() {
		return balance;
	}
	
	}
	
	
	
	public class BankingApp {
		
	public static void main(String[] args) {
		BankAccount acc = new BankAccount();
		acc.setBalance(234234);
		
		System.out.println(acc.getBalance());
		

	}

}
