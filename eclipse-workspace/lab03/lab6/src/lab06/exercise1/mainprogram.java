package exercise1; 
class Vehicle {
	 String brand;
	 int year;
	 Vehicle() {
	  this.brand = "Unknown";
	  this.year = 0;
	 }
	 Vehicle(String brand, int year) {
	  this.brand = brand;
	  this.year = year;
	 }
	 void Start() {
	  System.out.println("Brand: " + brand);
	  System.out.println("Year: " + year);
	 }
	}
public class mainprogram {
	 public static void main(String[] args) {
	  Vehicle v = new Vehicle("Toyota", 2026);
	  v.Start();
	  Car c = new Car("BMW", 2024, 4);
	  c.Start();
	  c.honk();
	  System.out.println("Brand: " + c.brand);
	  System.out.println("Year: " + c.year);
	  System.out.println("Number of doors: " + c.num_door);
	 }
	}