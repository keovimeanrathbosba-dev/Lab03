package lab5;

class Rectangle {
	private double width, length;

public Rectangle(double width, double length) {
	this.width = width;
	this.length = length;
}
public double getWidth() {
	return width;
}
public void setWidth(double width) {
	this.width = width;
}
public double getLength() {
	return length;
}
public void setLength(double length) {
	this.length = length;
}
public double CalArea() {
	return width * length;
}
public double CalPerimeter() {
	return 2 * (width + length);
}
}
class Circle {
	private double radius;
	
public Circle(double radius) {
	this.radius = radius;
}
public double getRadius() {
	return radius;
}
public void setRadius(double radius) {
	this.radius = radius;
}
public double CalSurface() {
	return Math.PI * radius * radius;
}
public double CalPerimeter() {
	return 2 * Math.PI * radius;
}
}
public class exercise6 {
	public static void main(String[] args) {
		Rectangle rec = new Rectangle(10, 15.67);
		System.out.println("--- Rectangle ---");
		System.out.println("Area: " + rec.CalArea());
		System.out.println("Perimeter: " + rec.CalPerimeter());
		
		Circle cir = new Circle(12.5);
		System.out.println("--- Circle ---");
		System.out.println("Surface: " + cir.CalSurface());
		System.out.println("Perimeter: " + cir.CalPerimeter());
	}
}