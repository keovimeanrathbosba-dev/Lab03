package practice3;

import java.util.ArrayList;
import java.util.Scanner;

class Employees {
    int N, id;
    String name;
    double salary, GroSal;
    
    public Employees(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
        this.GroSal = salary * 1.3;
    }

    public void Details() {
        System.out.println("Employee: " + name + " | ID: " + id + " | Basic Salary: " + salary + " | Gross Salary: " + GroSal);
    }
}

public class practice3 {
    private ArrayList<Employees> emp = new ArrayList<>();
    
    public void addEmployees(Employees emps) {
        emp.add(emps);
    }

    public void EmpInfo() {
        if (emp.isEmpty()) {
            System.out.println("No employee info was input.");
            return;
        }
        System.out.println("=======================================");
        for (Employees e : emp) {
            e.Details();
        }
        System.out.println("=======================================");
    }
    
    public static void main(String[] args) {
        practice3 mycompany = new practice3();
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the number of employees information that you want to store and display: ");
        int N = sc.nextInt();
        sc.nextLine();
        
        for (int i = 1; i <= N; i++) {
            System.out.println("Entering details for employee number " + i + ":");
            
            System.out.print("Enter employee name: ");
            String name = sc.nextLine();
            
            System.out.print("Enter the ID: ");
            int id = sc.nextInt();
            
            System.out.print("Enter the basic salary: ");
            double salary = sc.nextDouble();
            sc.nextLine(); 
            
            mycompany.addEmployees(new Employees(name, id, salary));
        }
        sc.close();
        mycompany.EmpInfo();
    }
}