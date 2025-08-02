package chapter06;

public class Account {
	private int balance;
	public static final int MIN_BALABNCE = 0;
	public static  final int MAX_BALANCE = 1000000;
	 
	 public int getBalance() {
		return balance;
	 };
	 
	 public void setBalance(int balance) {
		 if(balance > MAX_BALANCE || balance < MIN_BALABNCE) {
			 return;
		 }
		 this.balance = balance;
	 }
	 

}
