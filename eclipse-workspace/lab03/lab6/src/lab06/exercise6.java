package lab06;

class Shape {
	double area() {
		return 0;
	}
}
class Circle extends Shape {
	double radius;
	public Circle(double radius) {
		this.radius = radius;
	}
	public double area() {
		return Math.PI * radius * radius;
	}
	void printcir() {
		System.out.println("The area of the circle is: " + area());
	}
}
class Triangle extends Shape {
	double b, h;
	public Triangle( double b, double h) {
		this.b = b;
		this.h = h;
	}
	public double area() {
		return 0.5 * b * h;
	}
	void printtri() {
		System.out.println("The area of the triangle is: " + area());
	}
}
class Rectangle extends Shape {
	double a, b;
	public Rectangle(double a, double b) {
		this.a = a;
		this.b = b;
	}
	public double area() {
		return a * b;
	}
	void printrec() {
		System.out.println("The area of the rectangle is: " + area());
	}
}
public class exercise6 {
	public static void main(String[] args) {
		Circle cir = new Circle(30.67);
		cir.printcir();
		
		Rectangle rec = new Rectangle(6.7, 2.67);
		rec.printrec();
		
		Triangle tri = new Triangle(2.67, 1.67);
		tri.printtri();
	}
}