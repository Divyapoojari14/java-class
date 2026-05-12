abstract class Employee {
    protected String name;
    protected int id;
    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }
    abstract double calculateSalary();
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }
}
class FullTimeEmployee extends Employee {
    private double monthlySalary;
    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }
    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}
class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;
    public PartTimeEmployee(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    @Override
    double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}
class EmployeeTest {
    public static void main(String[] args) {
        Employee emp1 = new FullTimeEmployee("Divya", 101, 50000);
        Employee emp2 = new PartTimeEmployee("Deepika", 102, 500, 20);
        emp1.displayInfo();
        System.out.println("Salary: " + emp1.calculateSalary());
        System.out.println();
        emp2.displayInfo();
        System.out.println("Salary: " + emp2.calculateSalary());
    }
}