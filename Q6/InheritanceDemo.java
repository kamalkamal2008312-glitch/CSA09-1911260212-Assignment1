import model.*;

public class InheritanceDemo {
    public static void main(String[] args) {
        Patient[] patients = {
            new WalkInPatient("P1", "Rani", 30),
            new AppointmentPatient("P2", "Mohan", 45),
            new EmergencyPatient("P3", "Devi", 50)
        };

        for (Patient patient : patients) {
            System.out.println(patient.getClass().getSimpleName()
                    + " -> " + patient.getName()
                    + ", priority=" + patient.calculatePriority());
        }
    }
}
