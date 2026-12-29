import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class ValidationDemo {
    static Set<String> patientIds = new HashSet<>();
    static void registerPatient(String id, String name, int age) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Patient ID is required");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Patient name is required");
        if (age < 0 || age > 120) throw new IllegalArgumentException("Age is out of range");
        if (!patientIds.add(id)) throw new IllegalArgumentException("Duplicate patient ID");
        System.out.println("Registered: " + id + " - " + name);
    }
    static void validateAppointmentDate(LocalDate date) {
        if (date.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Appointment date cannot be in the past");
    }
    public static void main(String[] args) {
        registerPatient("P30", "Maya", 22);
        try { registerPatient("P30", "Duplicate", 20); }
        catch (IllegalArgumentException e) { System.out.println("Validation: " + e.getMessage()); }
        try { registerPatient(" ", "Invalid", 20); }
        catch (IllegalArgumentException e) { System.out.println("Validation: " + e.getMessage()); }
        try { validateAppointmentDate(LocalDate.now().minusDays(1)); }
        catch (IllegalArgumentException e) { System.out.println("Validation: " + e.getMessage()); }
    }
}