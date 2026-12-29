import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class DataRepresentationDemo {
    public static void main(String[] args) {
        String[] doctorNames = {"Dr. Meena", "Dr. Kumar"};
        String[][] slots = {
            {"09:00", "09:30"},
            {"10:00", "10:30", "11:00"}
        };
        int[] waitingTokens = {101, 102, 103};
        String patientId = "P001";
        int age = 35;
        LocalDate appointmentDate = LocalDate.now().plusDays(1);
        LocalTime appointmentTime = LocalTime.of(9, 30);
        BigDecimal fee = new BigDecimal("500.00");
        String paymentStatus = "PENDING";

        System.out.println("Patient: " + patientId + ", age: " + age);
        System.out.println("Appointment: " + appointmentDate + " " + appointmentTime);
        System.out.println("Fee: Rs. " + fee + ", status: " + paymentStatus);
        for (int i = 0; i < doctorNames.length; i++) {
            System.out.println(doctorNames[i] + " slots: " + String.join(", ", slots[i]));
        }
        System.out.println("Waiting tokens: " + java.util.Arrays.toString(waitingTokens));
    }
}
