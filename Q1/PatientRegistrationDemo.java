import java.util.ArrayList;
import java.util.List;

public class PatientRegistrationDemo {
    static class Patient {
        String id;
        String name;
        int age;
        Patient(String id, String name, int age) {
            if (id == null || id.isBlank() || name == null || name.isBlank() || age < 0)
                throw new IllegalArgumentException("Invalid patient details");
            this.id = id;
            this.name = name;
            this.age = age;
        }
        public String toString() {
            return id + " - " + name + ", Age: " + age;
        }
    }

    public static void main(String[] args) {
        List<Patient> patients = new ArrayList<>();
        patients.add(new Patient("P001", "Arun", 32));
        patients.add(new Patient("P002", "Lakshmi", 67));
        patients.add(new Patient("P003", "Ravi", 45));

        System.out.println("Registered patients:");
        for (Patient patient : patients) System.out.println(patient);
        System.out.println("Total patients: " + patients.size());
    }
}