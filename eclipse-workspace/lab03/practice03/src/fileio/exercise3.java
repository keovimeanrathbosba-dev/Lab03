package fileio;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class exercise3 {
	public static void main(String[] args) {
		File file = new File("Ex3StudentData.csv");
		try {
			Scanner input = new Scanner(System.in);
			FileWriter fw = new FileWriter(file, true);
			if (file.length() == 0) {
				fw.write("ID,NAME,GENDER\n");
			}
			for (int i = 1; i<= 3; i++) {
				System.out.println("Student " + i);
				System.out.print("Input Name: ");
				String name = input.nextLine();
				System.out.print("Input ID: ");
				int id = input.nextInt();
				input.nextLine();
				System.out.print("Input Gender: ");
				String gen = input.nextLine();
				
				fw.write("ID: " + id + " Name: " + name + "Gender: " + gen + " \n");
			}
			System.out.println("Student data saved successfully!");
			fw.close();
			input.close();
		} catch (IOException e) {
			e.getStackTrace();
		}
	}
	public class student {
		private int id;
		private String name;
		private String gender;
		
		public student(int id, String name, String gender) {
			this.id = id;
			this.name = name;
			this.gender = gender;
		}
		public int getID() {
			return id;
		}
		public String getName() {
			return name;
		}
		public String getGender() {
			return gender;
		}
	}
}