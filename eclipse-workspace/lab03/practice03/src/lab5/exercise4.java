package lab5;
class Employee {
	private String name, gender;
	private int age, id;
	private double salary;

public Employee (String name, int age, String gender, int id, double salary) {
	this.name = name;
	this.age = age;
	this.gender = gender;
	this.id = id;
	this.salary = salary;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public int getAge() {
	return age;
}
public void setAge(int age) {
	this.age = age;
}
public double getSal() {
	return salary;
}
public void setSal(double salary) {
	this.salary = salary;
}
}
public class exercise4 {
	public static void main(String[] args) {
		Employee emp = new Employee("Bosba", 19, "Female", 20250054, 1250);
		
		System.out.println("--- Initial Employee Details ---");
		System.out.println("Name: " + emp.getName());
		System.out.println("ID: " + emp.getId());
		System.out.println("Age: " + emp.getAge());
		System.out.println("Gender: " + emp.getGender());
		System.out.println("Salary: " + emp.getSal());
		
		emp.setAge(20);
		emp.setSal(2000);
		
		System.out.println("--- Updated Employee Details ---");
		System.out.println("Updated age: " + emp.getAge());
		System.out.println("Updated Salary: " + emp.getSal());
	}
}