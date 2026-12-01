package lab5;

class Books {
	double price;
	String title, author;
	
public Books () {
	this.title = "Unknown title";
	this.author = "Unknown author";
	this.price = 0.0;
}
public 	Books (String title, String author, double price)
	{
		this.price = price;
		this.title = title;
		this.author = author;
	}
public void details() {
	System.out.println("Title: " + title + " | " + "Author: " + author + " | " + "Price: " + price);
}
}
public class exercise3 {
	public static void main(String[] args) {
		Books book1 = new Books();
		System.out.println("Book 1 Details: ");
		book1.details();
		
		Books book2 = new Books("The Giver", "Lois Lowry", 12.99);
		System.out.println("Book 2 Details: ");
		book2.details();
	}
}