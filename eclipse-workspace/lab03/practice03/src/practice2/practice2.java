package practice2;

import java.util.ArrayList;
import java.util.Scanner;

 class Temp {
	 int N;
	 double C, F;
	 String name;
 
 
 public Temp (String name, double C)
 {
	 this.C = C;
	 this.F = (C * 9.0/5.0) + 32;
	 this.name = name;
 }
 
 public void TempDetails() {
	 System.out.println("City: " + name + " | Celsius: " + C + " °C | Fahrenheit: " + F + "°F");
 }
 }
 
 public class practice2 {
	 private ArrayList<Temp> temp = new ArrayList<>();
	 
	 public void addTemp(Temp temps) {
		 temp.add(temps);
	 }
public void FahVal() {
	if (temp.isEmpty()) {
		System.out.println("No temperature was input.");
		return;
	}
	System.out.println("=============================================");
	for (Temp t : temp) {
		t.TempDetails();
	}
	System.out.println("=============================================");
	}

 
 public static void main(String[] args) 
 {
	 practice2 mylibrary = new practice2();
	 Scanner sc = new Scanner(System.in);
	 
	 System.out.print("Enter the number of cities you want to know the temperature in: ");
	 int N = sc.nextInt();
	 sc.nextLine();
	 
	 for (int i = 1; i <= N; i++) {
		 System.out.print("Enter the name of city number " + i + " :");
		 String name = sc.nextLine();
		 
		 System.out.print("Enter the temperature in " + name + " in celsius: ");
		 double C = sc.nextDouble();
		 sc.nextLine();
		 
		 mylibrary.addTemp(new Temp(name, C));
	 }
	 sc.close();
	 mylibrary.FahVal();
 }
 }