package lab06;

class Payment {
	double amount;
	
	Payment() {
		this.amount = 0;
	}
	Payment(double amount) {
		this.amount = amount;
	}
	void printpayment() {
		System.out.println("Payment: " + amount);
	}
}
class CreditCardPayment extends Payment {
	CreditCardPayment(double amount) {
		super(amount);
	}
	void printccp() {
		System.out.println("Credit Card Payment: " + amount);
	}
}
class PayPalPayment extends Payment {
	PayPalPayment(double amount) {
		super(amount);
	}
	void printppp() {
		System.out.println("PayPal Payment: " + amount);
	}
}
class BankTransferPayment extends Payment {
	BankTransferPayment(double amount) {
		super(amount);
	}
	void printbtp() {
		System.out.println("Bank Transfer Payment: " + amount);
	}
}
public class exercise7 {
	public static void main(String[] args) {
		Payment pm = new Payment(12345.67);
		pm.printpayment();
		CreditCardPayment ccp = new CreditCardPayment(6767);
		ccp.printccp();
		PayPalPayment ppp = new PayPalPayment(67.67);
		ppp.printpayment();
		BankTransferPayment btp = new BankTransferPayment(167.67);
		btp.printbtp();
	}
}