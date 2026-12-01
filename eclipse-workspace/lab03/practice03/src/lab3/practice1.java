package practice1;
import java.util.ArrayList;
import java.util.Scanner;

class Books {
	int N, id;
	double price;
	String title, author;
	
public 	Books (int id, String title, String author, double price)
	{
		this.id = id;
		this.price = price;
		this.title = title;
		this.author = author;
	}
public double GetPrice() {
	return price;
}
public void details() {
	System.out.println("ID: " + id + " | " + "Title: " + title + " | " + "Author: " + author + " | " + "Price: " + price);
}
}
public class practice1 {
	private ArrayList<Books> book = new ArrayList<>();
	
	public void addBooks(Books books) {
		book.add(books);
	}
public void DisplayAllBooks() {
	System.out.println("Welcome to Library Management System.");
	if (book.isEmpty()) {
		System.out.println("No books in the system.");
		System.out.println("=========================================");
		return;
	}
	for (Books b : book) {
		b.details();
	}
	System.out.println("=========================================");
}
public double AvgPrice() {
	if (book.isEmpty()) {
		return 0;
	}
	double totalPrice = 0;
	for (Books b : book) {
		totalPrice += b.GetPrice();
	}
	return totalPrice / book.size();
}
public static void main(String[] args) {
	practice1 mylibrary = new practice1();
	Scanner sc = new Scanner(System.in);
	
	System.out.print("Enter the number of books you want to add: ");
	int N = sc.nextInt();
	sc.nextLine();
	
	for (int i = 1; i <= N; i++) {
		System.out.println("Enter the details for Book " + i + ":");
		System.out.print("Enter book id: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter Title: ");
		String title = sc.nextLine();
		
		System.out.print("Enter Author: ");
		String author = sc.nextLine();
		
		System.out.print("Enter price: ");
		double price = sc.nextDouble();
		sc.nextLine();
		mylibrary.addBooks(new Books(id, title, author, price));
	}
	sc.close();
	
	mylibrary.DisplayAllBooks();
	double avgprice = mylibrary.AvgPrice();
	System.out.printf("Average price of all books: $%.2f\n", avgprice);
    }
}