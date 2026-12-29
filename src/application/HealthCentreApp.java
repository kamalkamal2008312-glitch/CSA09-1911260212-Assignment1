package application;

import model.*;
import service.HealthCentreService;
import java.time.LocalDate;
import java.time.LocalTime;

public class HealthCentreApp {
    public static void main(String[] args) {
        HealthCentreService centre = new HealthCentreService("CHC-01");
        Doctor doctor = new Doctor("D01", "Dr. Meena", "General Medicine", 500.00);
        centre.addDoctor(doctor);

        Patient walkIn = new WalkInPatient("P001", "Arun", 32, true);
        Patient senior = new AppointmentPatient("P002", "Lakshmi", 67);
        Patient emergency = new EmergencyPatient("P003", "Ravi", 45);

        int t1 = centre.registerPatient(walkIn);
        int t2 = centre.registerPatient(senior);
        int t3 = centre.registerPatient(emergency);

        centre.bookAppointment(walkIn, doctor, LocalDate.now().plusDays(1),
                LocalTime.of(10, 0), Appointment.Mode.TELE_CONSULTATION);

        System.out.println("Tokens: " + t1 + ", " + t2 + ", " + t3);
        System.out.println("Next patient: " + centre.serveNextPatient());
        System.out.println("Bill for " + walkIn.getName() + ": Rs. " +
                centre.generateBill(walkIn, doctor).getAmountDue());
        System.out.println(centre.dailySummary());
    }
}
