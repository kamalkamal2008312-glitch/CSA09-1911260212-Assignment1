import model.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class ObjectConstructionDemo {
    public static void main(String[] args) {
        Patient patient = new WalkInPatient("P104", "Anu", 28);
        Patient eligiblePatient = new WalkInPatient("P105", "Ravi", 41, true);
        Doctor doctor = new Doctor("D02", "Dr. Kumar", "General Medicine", 450.00);
        Appointment appointment = new Appointment(patient, doctor,
                LocalDate.now().plusDays(1), LocalTime.of(9, 30));
        Bill bill = new Bill(eligiblePatient, doctor);

        System.out.println(patient);
        System.out.println("Doctor: " + doctor.getName());
        System.out.println("Appointment mode: " + appointment.getMode());
        System.out.println("Bill after subsidy: Rs. " + bill.getAmountDue());
    }
}
