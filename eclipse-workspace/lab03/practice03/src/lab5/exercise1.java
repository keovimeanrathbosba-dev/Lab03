package lab5;

public class exercise1 {
	public static void main(String[] args) {
		int sum = 0; 
		for (int i = 0; i <= 100; i++) {
			if (i % 2 == 0) {
				sum += i;
		}
	}
		System.out.println("The sum of even number from 1 to 100 is: " + sum);
	}
	
}