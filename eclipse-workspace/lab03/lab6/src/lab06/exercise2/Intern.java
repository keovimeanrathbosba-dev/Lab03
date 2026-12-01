package exercise2;

public class Intern extends Employee {
	Intern(String name, double salary) {
		super(name, salary);
	}
	public double calculate_bonus() {
		return salary * 0.05;
	}
}