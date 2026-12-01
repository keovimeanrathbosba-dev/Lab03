package lab06;

public class MainProgram {
	public static void main(String[] args) {
		student s1 = new student("Bosba", 19, "04092007", "1064", "Software Engineering");
		person p1 = new person("p20250054");
		person p2 = new person();
		
		
		System.out.println("------------------");
		p1.display();
		s1.display();
		
		System.out.println(s1.name);
		System.out.println(s1.studentID);
		System.out.println(p1.citizenID);
	}
}