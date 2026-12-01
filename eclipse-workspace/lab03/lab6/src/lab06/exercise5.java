package lab06;

class LibraryItem {
	String title;
	int id;
	LibraryItem() {
		this.title = "Unkown";
		this.id = 0;
	}
	LibraryItem(String title, int id) {
		this.title = title;
		this.id = id;
	}
	void Display_info() {
		System.out.println("Title: " + title);
		System.out.println("ID of the book: " + id);
	}
}
class Book extends LibraryItem {
	Book(String title, int id) {
		super(title, id);
	}
	public void Display_info() {
		System.out.println("=== Book information ===");
		System.out.println("Title: " + title);
		System.out.println("ID of the book: " + id);
	}
}
public class exercise5 {
	public static void main(String[] args) {
		Book b = new Book("The Giver", 97803857);
		b.Display_info();
	}
}