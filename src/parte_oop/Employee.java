package parte_oop;

public class Employee {

    String name;
    int employeeId;
    double salary;

    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: Rs. " + salary);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("Rahul", 101, 25000);

        e1.displayDetails();
    }
}