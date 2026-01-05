import java.util.Scanner;
class Employee1 {
    String name;
    double salary;

    public Employee1(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    public void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
    }
}
class Manager extends Employee1 {
    double bonus;

    public Manager(String name, double salary, double bonus) {
        super(name, salary);
        this.bonus = bonus;
    }

       public void displayManagerDetails() {
    
        super.displayDetails();
        System.out.println("Manager Bonus: " + bonus);
    }

    public double getSalaryWithBonus() {
        return super.salary + bonus;
    }
}

public class EmployeeManagerDemo {
    public static void main(String[] args) {
        Manager manager = new Manager("Alice", 50000, 5000);

        manager.displayManagerDetails();

        System.out.println("Total Salary with Bonus: " + manager.getSalaryWithBonus());
    }
}
