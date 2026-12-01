package practice5;
import java.util.ArrayList;
import java.util.Scanner;

class Customers {
	int N;
	String name, accno;
	double balance;
	
	public Customers(String accno, String name, double balance) {
		this.accno = accno;
		this.name = name;
		this.balance = balance;
		}
	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
			System.out.println("Successfully deposited $" + amount);
		} else {
			System.out.println("Invalid deposit amount.");
		}
	}
	public void withdraw(double amount) {
		if (amount <= 0) {
			System.out.println("Invalid withdrawal amount.");
		} else if (amount > balance) {
			System.out.println("Transaction failed: Insufficient balance.");
		} else {
			balance -= amount;
			System.out.println("Successfully withdraw $ " + amount);
		}
	}
	public void Details() {
		System.out.println("Updated account details for customers: " + name + "| updated balance: " + balance);
	}
}
public class practice5 {
	private ArrayList<Customers> cus = new ArrayList<>();
	public void addCustomers(Customers Cus) {
		cus.add(Cus);
	}
	public void CusInfo() {
		if (cus.isEmpty()) {
			System.out.print("No customer info was entered.");
		}
		System.out.print("===================================");
		for (Customers c : cus) {
			c.Details();
		}
		System.out.print("===================================");
	}
public static void main(String[] args) {
		practice5 bank = new practice5();
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number of customers: ");
		int N = sc.nextInt();
		sc.nextLine();
		
		for (int i = 1; i <= N; i++) {
			System.out.println("Entering details for customer " + i + ":");
			String accno;
			while (true) {
				System.out.print("Enter 14-digit Account Number: ");
				accno = sc.nextLine();
				
				if (accno.length() == 14 && accno.matches("\\d+")) {
					break;
				}
				System.out.println("Error: Account number must be exactly 14 digits. Please try again.");
			}
			System.out.print("Enter Customer name: ");
			String name = sc.nextLine();
			
			System.out.print("Enter initial balance: ");
			double balance = sc.nextDouble();
			sc.nextLine();
			
			bank.addCustomers(new Customers(accno, name, balance));
		}
		
		System.out.println("--- Perform Transactions --- ");
		System.out.print("Enter account number to transact on: ");
		String targetAcc = sc.nextLine();
		
		Customers targetCustomer = null;
		for (Customers c: bank.cus) {
			if (c.accno.equals(targetAcc)) {
				targetCustomer = c;
				break;
			}
		}
		
		if (targetCustomer != null) {
			System.out.print("Do you want to Deposit or Withdraw? ");
			String choice = sc.nextLine().trim().toLowerCase();
		
		
		
		if (choice.equals("deposit")) {
			System.out.print("How much do you wish to deposti? ");
			double amount = sc.nextDouble();
			targetCustomer.deposit(amount);
			
		} else if (choice.equals("withdraw")) {
			System.out.print("How much do you wish to withdraw? :");
			double amount = sc.nextDouble();
			targetCustomer.withdraw(amount);
		} else {
			System.out.println("Invalid choice.");
		} 
}
		else {
			System.out.println("Account not found!");
		}
		sc.close();
		bank.CusInfo();
	}
}