package lab06;

class Product {
	String name;
	double price;

	Product() {
		this.name = "Unknown";
		this.price = 0;
	}

	Product(String name, double price) {
		this.name = name;
		this.price = price;
	}

	public String get_info() {
		return "Name of the product: " + name +
				"\nPrice of the product: $" + price;
	}
}
class Electronics extends Product {
	int warranty;

	Electronics(String name, double price, int warranty) {
		super(name, price);
		this.warranty = warranty;
	}
	public String get_info() {
		return "Name of the Electronic: " + name +
				"\nPrice of the electronic: $" + price +
				"\nThe warranty: " + warranty + " months";
	}
}
class Clothing extends Product {
	String size;

	Clothing(String name, double price, String size) {
		super(name, price);
		this.size = size;
	}
	public String get_info() {
		return "Name of the clothing: " + name +
				"\nPrice of the clothing: $" + price +
				"\nSize of the clothing: " + size;
	}
}
class Storebook extends Product {
	String author;

	Storebook(String name, double price, String author) {
		super(name, price);
		this.author = author;
	}
	public String get_info() {
		return "Name of the book: " + name +
				"\nPrice of the book: $" + price +
				"\nThe author of the book: " + author;
	}
}
public class exercise8 {
	public static void main(String[] args) {
		Product pro = new Product("shampoo", 6.7);
		System.out.println(pro.get_info());
		System.out.println();

		Electronics ele = new Electronics("Curling iron", 26.5, 6);
		System.out.println(ele.get_info());
		System.out.println();

		Clothing clo = new Clothing("Hoodie", 12.3, "Medium");
		System.out.println(clo.get_info());
		System.out.println();

		Storebook b = new Storebook("The Giver", 12.99, "Lois Lowry");
		System.out.println(b.get_info());
	}
}