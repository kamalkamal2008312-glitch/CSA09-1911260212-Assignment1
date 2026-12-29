import java.time.LocalDate;
import java.time.LocalTime;

public class ObjectConstructionDemo {
    static class Patient {
        String id, name; int age;
        Patient(String id, String name, int age) { this.id=id; this.name=name; this.age=age; }
    }
    static class Doctor {
        String name, specialization; double fee;
        Doctor(String name, String specialization, double fee) {
            this.name=name; this.specialization=specialization; this.fee=fee;
        }
    }
    static class Appointment {
        Patient patient; Doctor doctor; LocalDate date; LocalTime time;
        Appointment(Patient p, Doctor d, LocalDate date, LocalTime time) {
            patient=p; doctor=d; this.date=date; this.time=time;
        }
    }
    public static void main(String[] args) {
        Patient patient = new Patient("P104", "Anu", 28);
        Doctor doctor = new Doctor("Dr. Kumar", "General Medicine", 450.00);
        Appointment appointment = new Appointment(patient, doctor,
                LocalDate.now().plusDays(1), LocalTime.of(9, 30));
        System.out.println("Patient: " + appointment.patient.name);
        System.out.println("Doctor: " + appointment.doctor.name);
        System.out.println("Date: " + appointment.date);
        System.out.println("Time: " + appointment.time);
        System.out.println("Consultation fee: Rs. " + appointment.doctor.fee);
    }
}