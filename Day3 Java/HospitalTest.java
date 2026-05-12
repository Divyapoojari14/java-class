abstract class Patient {
    protected String patientId;
    protected String name;
    public Patient(String patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }
    abstract double calculateBill();
    public void displayInfo() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
    }
}
class InPatient extends Patient {
    private int daysStayed;
    private double dailyRate;
    public InPatient(String patientId, String name, int daysStayed, double dailyRate) {
        super(patientId, name);
        this.daysStayed = daysStayed;
        this.dailyRate = dailyRate;
    }
    @Override
    double calculateBill() {
        return daysStayed * dailyRate;
    }
}
class OutPatient extends Patient {
    private int consultationFee;
    public OutPatient(String patientId, String name, int consultationFee) {
        super(patientId, name);
        this.consultationFee = consultationFee;
    }
    @Override
    double calculateBill() {
        return consultationFee;
    }
}
class HospitalTest {
    public static void main(String[] args) {
        Patient p1 = new InPatient("IP101", "Divya", 5, 2000);
        Patient p2 = new OutPatient("OP101", "Deepika", 500);
        p1.displayInfo();
        System.out.println("Bill Amount: ₹" + p1.calculateBill());
        System.out.println();
        p2.displayInfo();
        System.out.println("Bill Amount: ₹" + p2.calculateBill());
    }
}