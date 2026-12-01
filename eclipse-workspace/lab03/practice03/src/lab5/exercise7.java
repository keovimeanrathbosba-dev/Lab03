package lab5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class SumThread extends Thread {
	private int n;
	
	public SumThread(int n) {
		this.n = n;
	}
	public void run() {
		int sum = 0;
		for (int i = 1; i <= n; i++) {
			sum += i;
		}
		System.out.println("SumThread: Sum from 1 to " + n + " = " + sum);
	}
}

class PrimeThread extends Thread {
	public void run() {
		System.out.println("PrimeThread: Primes between 1 and 100: ");
		for (int i = 2; i <= 100; i++) {
			boolean isPrime = true;
			for (int j = 2; j <= Math.sqrt(i); j++) {
				if (i % j == 0) {
					isPrime = false;
					break;
				}
			}
			if (isPrime) {
				System.out.print(i + " ");
			}
		}
		System.out.println();
	}
}
class Student {
	String name, gender, id;
	int age;
	public Student(String name, String id, int age, String gender) {
		this.name = name;
		this.id = id;
		this.age = age;
		this.gender = gender;
	}
	public String toString() {
		return name + " (" + id + ")";
	}
}
class csvReaderThread extends Thread {
	private String filename;
	
	public csvReaderThread(String filename) {
		this.filename = filename;
	}
	
	public void run() {
		List<Student> stu = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
			String line;
			while ((line = br.readLine()) != null) {
				String[] data = line.split(", ");
				if (data.length == 4) {
					stu.add(new Student(data[0].trim(), data[1].trim(), Integer.parseInt(data[2].trim()), data[3].trim()));
				}
			}
			System.out.println("csvReaderThread: Successfully loaded " + stu.size() + " students.");
		} catch (IOException e) {
			System.out.println("csvReaderThread: Could not read file " + e.getMessage());
		}
	}
}
public class exercise7 {
	public static void main(String[] args) {
		SumThread thread1 = new SumThread(67);
		PrimeThread thread2 = new PrimeThread();
		csvReaderThread thread3 = new csvReaderThread("data.csv");
		
		thread1.start();
		thread2.start();
		thread3.start();
	}
}