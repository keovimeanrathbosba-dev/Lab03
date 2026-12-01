package practice4;

import java.util.ArrayList;
import java.util.Scanner;

class Students {
	int N, id;
	String name;
	double total, avg;
	char grade;
	
	public Students(int id, String name, double total, double avg, char grade) {
		this.id = id;
		this.name = name;
		this.total = total;
		this.avg = avg;
		this.grade = grade;
	}
	public void Details() {
		System.out.println("Student: " + name + " | ID: " + id + " | Total marks: " + total + " | The average of 5 subjects is: " + avg + " | Grade: " + grade);
	}
}
public class practice4 {
	private ArrayList<Students> student = new ArrayList<>();
	public void addStudents(Students stu) {
		student.add(stu);
	}
	public void StuInfo() {
		if (student.isEmpty()) {
			System.out.println("No student info was input.");
			return;
		}
		System.out.println("=======================================");
		for (Students s: student) {
			s.Details();
		}
		System.out.println("=======================================");
	}
	public static void main(String[] args) {
		practice4 studata = new practice4();
		Scanner sc = new Scanner(System.in);
		
		String[] subjects = new String[5];
		System.out.println("Enter the 5 subjects that you want to store the scores in: ");
		for (int i = 0; i < 5; i++) {
			System.out.print("Subject " + (i + 1) + ": ");
			subjects[i] = sc.nextLine();
		}
		
		System.out.print("Enter the number of student information that you want to store and display: ");
		int N = sc.nextInt();
		sc.nextLine();
		
		for (int i = 1; i <= N; i++) {
		System.out.println(" Enter details for students " + i + " ---");
		
		System.out.print("Enter student name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter the ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		double total = 0;
		double[] scores = new double[5];		
		
		for (int j = 0; j < 5; j++) {
			System.out.print("Enter score for " + subjects[j] + ": ");
			scores[j] = sc.nextDouble();
			total += scores[j];
		}
		sc.nextLine();
		double avg = total /5.0;
		char grade;
		if (avg >= 90) {
			grade = 'A';
		}
		else if (avg >= 75) {
			grade = 'B';
		}
		else if (avg >= 50) {
			grade = 'C';
		}
		else {
			grade = 'F';
		}
		studata.addStudents(new Students(id, name, total, avg, grade));
	}
		sc.close();
		System.out.println("Display all student records: ");
		studata.StuInfo();
	}
}