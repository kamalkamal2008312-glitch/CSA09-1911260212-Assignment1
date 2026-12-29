import model.*;
import service.HealthCentreService;
import java.time.LocalDate;
import java.time.LocalTime;

public class ValidationDemo {
    public static void main(String[] args) {
        HealthCentreService centre = new HealthCentreService("VALIDATION");
        Doctor doctor = new Doctor("D30", "Dr. Siva", "General Medicine", 350.00);
        centre.addDoctor(doctor);
        Patient patient = new WalkInPatient("P30", "Maya", 22);
        centre.registerPatient(patient);

        try {
            centre.bookAppointment(patient, doctor, LocalDate.now().plusDays(1),
                    LocalTime.of(10, 0), Appointment.Mode.IN_PERSON);
            System.out.println("First appointment accepted");
            centre.bookAppointment(patient, doctor, LocalDate.now().plusDays(1),
                    LocalTime.of(10, 0), Appointment.Mode.IN_PERSON);
        } catch (IllegalArgumentException exception) {
            System.out.println("Validation message: " + exception.getMessage());
        }

        try {
            new WalkInPatient(" ", "Invalid", 20);
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid ID rejected: " + exception.getMessage());
        }
    }
}
