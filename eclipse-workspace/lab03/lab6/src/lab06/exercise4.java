package lab06;

class BankAccount {
	int acc_num;
	double balance;
	BankAccount() {
		this.acc_num = 0;
		this.balance = 0;
	}
	BankAccount(int acc_num, double balance) {
		this.acc_num = acc_num;
		this.balance = balance;
	}
	void printba() {
		System.out.println("Account number: " + acc_num);
		System.out.println("balance: " + balance);
	}
}
class SavingsAccount extends BankAccount {
	double int_rate;
	SavingsAccount(int acc_num, double balance, double int_rate) {
		super(acc_num, balance);
		this.int_rate = int_rate;
	}
	void printsav() {
		printba();
		System.out.println("Interest rate: " + int_rate);
	}
}
public class exercise4 {
	public static void main(String[] args) {
		SavingsAccount sav = new SavingsAccount(20250054, 123.45, 20.67);
		sav.printsav();
	}
}