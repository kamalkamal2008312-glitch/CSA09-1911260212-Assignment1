public class InheritanceDemo {
    static class Patient {
        String name;
        Patient(String name) { this.name = name; }
        int calculatePriority() { return 5; }
    }
    static class WalkInPatient extends Patient {
        WalkInPatient(String name) { super(name); }
        int calculatePriority() { return 4; }
    }
    static class AppointmentPatient extends Patient {
        AppointmentPatient(String name) { super(name); }
        int calculatePriority() { return 3; }
    }
    static class EmergencyPatient extends Patient {
        EmergencyPatient(String name) { super(name); }
        int calculatePriority() { return 1; }
    }
    public static void main(String[] args) {
        Patient[] patients = { new WalkInPatient("Rani"),
            new AppointmentPatient("Mohan"), new EmergencyPatient("Devi") };
        for (Patient patient : patients)
            System.out.println(patient.getClass().getSimpleName() + " -> "
                    + patient.name + ", priority=" + patient.calculatePriority());
    }
}