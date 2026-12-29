import model.*;

public class PolymorphismDemo {
    public static void main(String[] args) {
        Patient[] patients = {
            new WalkInPatient("P11", "Rani", 30),
            new AppointmentPatient("P12", "Mohan", 40),
            new EmergencyPatient("P13", "Devi", 50)
        };

        for (Patient patient : patients) {
            System.out.println(patient.getName()
                    + " has priority " + patient.calculatePriority());
        }

        Patient sameIdA = new WalkInPatient("P20", "A", 20);
        Patient sameIdB = new AppointmentPatient("P20", "B", 22);
        System.out.println("Same patient ID: " + sameIdA.equals(sameIdB));
        System.out.println("Matching hash code: "
                + (sameIdA.hashCode() == sameIdB.hashCode()));
    }
}
