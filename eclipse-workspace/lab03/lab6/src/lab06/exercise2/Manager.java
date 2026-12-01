package exercise2;

public class Manager extends Employee {
	Manager(String name, double salary) {
		super(name, salary);
	}
	public double calculate_bonus() {
		return salary * 0.20;
	}
}