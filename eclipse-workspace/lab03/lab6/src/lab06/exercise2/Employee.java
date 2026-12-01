package exercise2;

public class Employee {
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
