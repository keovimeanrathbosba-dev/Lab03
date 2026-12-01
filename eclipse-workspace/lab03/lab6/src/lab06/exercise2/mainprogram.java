package exercise2;

class Employee {
	String name;
	double salary;
	
	Employee() {
		this.name = "Unknown";
		this.salary = 0;
	}
	Employee(String name, double salary) {
		this.name = name;
		this.salary = salary;
	}
	public double calculate_bonus() {
		return salary * 0.10;
	}
	void printem() {
		System.out.println("Name of employee: " + name);
		System.out.println("Salary and bonus: " + (salary + calculate_bonus()));
	}
}
class Manager extends Employee {
	Manager(String name, double salary) {
		super(name, salary);
	}
	public double calculate_bonus() {
		return salary * 0.20;
	}
}
class Intern extends Employee {
	Intern(String name, double salary) {
		super(name, salary);
	}
	public double calculate_bonus() {
		return salary * 0.05;
	}
}
public class mainprogram {
	public static void main(String[] args) {
		System.out.println("\n--- Employee Data ---");
		Employee em = new Employee("Bosba", 1250);
		em.printem();
		
		System.out.println("\n--- Intern Data ---");
		Intern in = new Intern("Socheat", 500);
		in.printem();
		
		System.out.println("\n--- Manager Data ---");
		Manager ma = new Manager("Rommnea", 2000);
		ma.printem();
		
	}
}