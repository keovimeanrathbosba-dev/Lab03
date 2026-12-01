package lab06;

public class person {
	public String name;
	protected int age;
	protected String citizenID;
	
	person() {
		this.name = "Unknown NAME";
		this.age = 0;
		this.citizenID = "Unknown ID";
	}
	person(String name, int age, String citizenID) {
		this.name = name;
		this.age = age;
		this.citizenID = citizenID;
	}
	
	person(String citizenID) {
		this.citizenID = citizenID;
		this.name = "";
	}
	void display() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Citizen ID: " + citizenID);
		System.out.println("------------------");
	}
}