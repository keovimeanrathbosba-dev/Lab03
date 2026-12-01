package lab5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class SumTask implements Runnable {
	private final int n;

	public SumTask(int n) {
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
class PrimeTask implements Runnable {
	public void run() {
		StringBuilder sb = new StringBuilder("PrimeTask: Primes between 1 and 100: ");
		for (int i = 2; i <= 100; i++) {
			boolean isPrime = true;
			for (int j = 2; j <= Math.sqrt(i); j++) {
				if (i % j == 0) {
					isPrime = false;
					break;
				}
			}
			if (isPrime) {
				sb.append(i).append(" ");
			}
		}
		System.out.println(sb);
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

class csvReaderTask implements Runnable {
	private final String filename;

	public csvReaderTask(String filename) {
		this.filename = filename;
	}
	public void run() {
		List<Student> stu = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
			String line;
			while ((line = br.readLine()) != null) {
				String[] data = line.split(", ");
				if (data.length == 4) {
					stu.add(new Student(
						data[0].trim(),
						data[1].trim(),
						Integer.parseInt(data[2].trim()),
						data[3].trim()
					));
				}
			}
			System.out.println("csvReaderThread: Successfully loaded " + stu.size() + " students.");
		} catch (IOException e) {
			System.out.println("csvReaderThread: Could not read file " + e.getMessage());
		}
	}
}
public class exercise8 {
	public static void main(String[] args) {
		Thread thread1 = new Thread(new SumTask(67));
		Thread thread2 = new Thread(new PrimeTask());
		Thread thread3 = new Thread(new csvReaderTask("data.csv"));

		thread1.start();
		thread2.start();
		thread3.start();
	}
}
