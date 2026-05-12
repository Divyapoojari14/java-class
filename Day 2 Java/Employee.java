class Employee {
    private double salary;
    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid Salary!");
        }
    }
    public double getSalary() {
        return salary;
    }

    public static void main(String[] args) {
        Employee emp1 = new Employee();
        emp1.setSalary(50000);
        System.out.println("Employee Salary: " + emp1.getSalary());
    }
}