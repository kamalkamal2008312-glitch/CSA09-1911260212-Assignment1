public class PolymorphismDemo {
    static class Patient {
        String id, name;
        Patient(String id, String name) { this.id=id; this.name=name; }
        int calculatePriority() { return 5; }
        public boolean equals(Object obj) {
            return obj instanceof Patient && id.equals(((Patient)obj).id);
        }
        public int hashCode() { return id.hashCode(); }
    }
    static class WalkInPatient extends Patient {
        WalkInPatient(String id, String name) { super(id,name); }
        int calculatePriority() { return 4; }
    }
    static class EmergencyPatient extends Patient {
        EmergencyPatient(String id, String name) { super(id,name); }
        int calculatePriority() { return 1; }
    }
    public static void main(String[] args) {
        Patient[] patients = { new WalkInPatient("P11","Rani"),
            new EmergencyPatient("P12","Devi") };
        for (Patient patient : patients)
            System.out.println(patient.name + " has priority " + patient.calculatePriority());
        Patient a = new WalkInPatient("P20","A");
        Patient b = new EmergencyPatient("P20","B");
        System.out.println("Same patient ID: " + a.equals(b));
        System.out.println("Matching hash code: " + (a.hashCode()==b.hashCode()));
    }
}