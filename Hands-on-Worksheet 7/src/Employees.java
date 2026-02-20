class Employee {
    int id;
    String name;
    double basic;

    Employee(int i, String n, double b) {
        id = i;
        name = n;
        basic = b;
    }

    double calculateSalary() {
        return basic + (basic * 0.10); // 10% allowance
    }

    void displayDetails() {
        System.out.println("ID: " + id +
                " Name: " + name +
                " Salary: " + calculateSalary());
    }
}

public class Employees {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Ravi", 30000);
        Employee e2 = new Employee(102, "Arun", 25000);
        Employee e3 = new Employee(103, "Kumar", 28000);

        e1.displayDetails();
        e2.displayDetails();
        e3.displayDetails();
    }
}