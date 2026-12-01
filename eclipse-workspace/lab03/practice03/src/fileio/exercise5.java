package fileio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.io.IOException;

public class exercise5 {
	public static void main(String[] args) {
		ArrayList<String> studentData = new ArrayList<>();
		
		try (BufferedReader reader = new BufferedReader(new FileReader("Ex3StudentData.csv"))) {
            String line;
            while ((line = reader.readLine()) != null) {
            	if (!line.isEmpty()) {
            		studentData.add(line);
            		}
            }
	    }  catch (IOException e) {
    e.printStackTrace();
}
		studentData.add("seng");
		studentData.add("lyfang");
		studentData.add("Chara");
		
		Collections.sort(studentData);
		try (
				BufferedWriter writer = new BufferedWriter(new FileWriter("StudentData.csv"))) {
			for (String row : studentData) {
				writer.write(row);
				writer.newLine();
			}
			System.out.println("Data written successfully.");
		} catch (IOException e) {
		    e.printStackTrace();
		}
}
}