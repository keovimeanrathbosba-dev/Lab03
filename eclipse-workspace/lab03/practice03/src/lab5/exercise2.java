package lab5;

import java.util.Scanner;

public class exercise2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
		System.out.println("Welcome to our calculator! ");
		System.out.println("1. Addition (+) ");
		System.out.println("2. Subtraction (-) ");
		System.out.println("3. Multiplication (*) ");
		System.out.println("4. Division (/) ");
		System.out.println("5. Sum from 1 to n");
		System.out.println("6. Exit ");
		System.out.print("What operation do you want to select? (1-6) :");
		choice = sc.nextInt();
		
		if (choice <=4 && choice >= 1) {
			System.out.print("Enter the first number: ");
			double n1 = sc.nextDouble();
			sc.nextLine();
			System.out.print("Enter the second number: ");
			double n2 = sc.nextDouble();
			sc.nextLine();	
			switch (choice) {
			case 1: 
				System.out.println("The result of the addition is: " + (n1 + n2));
				break;
			case 2: 
				System.out.println("The result of the subtraction is: " + (n1 - n2));
				break;
			case 3:
				System.out.println("The result of the multiplication is: " + (n1 * n2));
				break;
			case 4:
				if (n2 != 0) {
				System.out.println("The result of the division is: " + (n1 / n2));
				} 
				else {
					System.out.println("Error: Cannot divide by Zero.");
				}
				break;
			default:
				System.out.println("Invalid choice.");
				break;
				}
	} else if (choice == 5) {
		System.out.print("Enter the number you want to sum it up to: ");
		int n = sc.nextInt();
		sc.nextLine();
		double sum = 0;
		for (int i = 1; i <= n; i++) {
			sum += i;
		}
		System.out.println("The sum from 1 to " + n + " is " + sum);
	}
	else if (choice == 6) {
		System.out.println("Exiting the program. Goodbye!");
	}
	else {
		System.out.println("Invalid choice, please enter the correct number.");
	}
} while (choice != 6); 
 sc.close();
}
}
