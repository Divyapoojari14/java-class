class Student {
    String name;
    int rollNo;
    double marks;
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Deepika";
        s1.rollNo = 101;
        s1.marks = 89.5;
        s1.displayDetails();
    }
}