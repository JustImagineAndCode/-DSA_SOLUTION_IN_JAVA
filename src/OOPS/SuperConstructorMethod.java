package OOPS;

class Patient {
    public String pid;
    public String pname;
    public int age;

    public Patient(String pid, String pname, int age) {
        this.pid = pid;
        this.pname = pname;
        this.age = age;
    }

    public void pdetails() {
        System.out.println("PATIENT ID: " + pid);
        System.out.println("PATIENT NAME: " + pname);
        System.out.println("AGE: " + age);
    }
}

// ✅ Corrected class header (removed '()' from class name)
class LabTest extends Patient {
    public String testnm;
    public String testdt;
    public double price;

    // ✅ Constructor calling super()
    public LabTest(String pid, String pname, int age, String testnm, String testdt, double price) {
        super(pid, pname, age); // call to parent class constructor
        this.testnm = testnm;
        this.testdt = testdt;
        this.price = price;
    }

    public void testDetails() {
        pdetails(); // inherited method from Patient
        System.out.println("TEST NAME: " + testnm);
        System.out.println("TEST DATE: " + testdt);
        System.out.println("PRICE: " + price);
    }
}

public class SuperConstructorMethod {
    public static void main(String[] args) {
        // Creating object of LabTest (which is also a Patient)
        LabTest test = new LabTest("P1001", "John Doe", 35, "Blood Test", "17/04/2025", 1200.00);

        // Displaying full details
        test.testDetails();
    }
}
