package application;

import model.*;
import service.HealthCentreService;
import java.time.LocalDate;
import java.time.LocalTime;

public class HealthCentreTests {
    private static int passed = 0;

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("PASS: " + name);
    }

    private static void expectFailure(String name, Runnable action) {
        try {
            action.run();
            throw new AssertionError("FAILED: " + name + " (exception not thrown)");
        } catch (IllegalArgumentException expected) {
            passed++;
            System.out.println("PASS: " + name);
        }
    }

    public static void main(String[] args) {
        HealthCentreService centre = new HealthCentreService("TEST-01");
        Doctor doctor = new Doctor("TD1", "Dr Test", "General Medicine", 500.00);
        centre.addDoctor(doctor);

        Patient walkIn = new WalkInPatient("TP1", "Asha", 25, true);
        Patient senior = new AppointmentPatient("TP2", "Bala", 65);
        Patient emergency = new EmergencyPatient("TP3", "Charan", 40);

        int token1 = centre.registerPatient(walkIn);
        check("valid patient receives token", token1 > 0);
        expectFailure("duplicate patient ID rejected",
                () -> centre.registerPatient(new WalkInPatient("TP1", "Duplicate", 20)));

        LocalDate tomorrow = LocalDate.now().plusDays(1);
        Appointment tele = centre.bookAppointment(walkIn, doctor, tomorrow,
                LocalTime.of(10, 0), Appointment.Mode.TELE_CONSULTATION);
        check("tele-consultation mode stored", tele.getMode() == Appointment.Mode.TELE_CONSULTATION);
        expectFailure("conflicting appointment rejected",
                () -> centre.bookAppointment(senior, doctor, tomorrow,
                        LocalTime.of(10, 0), Appointment.Mode.IN_PERSON));
        expectFailure("past appointment date rejected",
                () -> centre.bookAppointment(walkIn, doctor, LocalDate.now().minusDays(1),
                        LocalTime.of(9, 0), Appointment.Mode.IN_PERSON));

        centre.registerPatient(senior);
        centre.registerPatient(emergency);
        check("emergency patient served first", centre.serveNextPatient().equals(emergency));

        Bill subsidisedBill = centre.generateBill(walkIn, doctor);
        check("20 percent subsidy gives Rs. 400.00",
                subsidisedBill.getAmountDue().compareTo(new java.math.BigDecimal("400.00")) == 0);
        check("bill supports Payable contract",
                subsidisedBill.amountPayable().compareTo(new java.math.BigDecimal("400.00")) == 0);
        check("bill supports Notifiable contract",
                subsidisedBill instanceof Notifiable);

        expectFailure("negative doctor fee rejected",
                () -> new Doctor("BAD", "Dr Bad", "General", -1.0));

        HealthCentreService empty = new HealthCentreService("EMPTY");
        check("empty queue returns null", empty.serveNextPatient() == null);

        System.out.println("Tests passed: " + passed);
    }
}
