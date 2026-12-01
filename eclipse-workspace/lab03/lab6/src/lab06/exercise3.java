package lab06;

class Person {
	String name;
	Person() {
		this.name = "Unknown";
	}
	Person(String name) {
		this.name = name;
	}
	void printname() {
		System.out.println("Name: " + name);
	}
}
class Student extends Person {
	int stu_id;
	Student(String name, int stu_id) {
		super(name);
		this.stu_id = stu_id;
	}
	void printid() {
		System.out.println("Name: " + name);
		System.out.println("Student ID: " + stu_id);
	}
}
class OnlineStudent extends Student {
	int zoom_id;
	OnlineStudent(String name, int stu_id, int zoom_id) {
		super(name, stu_id);
		this.zoom_id = zoom_id;
	}
	void printzoomid() {
		System.out.println("Name: " + name);
		System.out.println("Student ID: " + stu_id);
		System.out.println("Zoom ID: " + zoom_id);
	}
}
public class exercise3 {
	public static void main(String[] args) {
		OnlineStudent os = new OnlineStudent("Bosba", 20250054, 2020202025);
		os.printzoomid();
	}
}