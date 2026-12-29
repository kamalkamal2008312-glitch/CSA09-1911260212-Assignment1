import model.*;

public class InterfaceDemo {
    public static void main(String[] args) {
        Doctor doctor = new Doctor("D20", "Dr. Nila", "General Medicine", 600.00);
        Patient patient = new WalkInPatient("P20", "Kiran", 26, true);
        Bill bill = new Bill(patient, doctor);

        Payable payable = bill;
        Notifiable notifiable = bill;
        System.out.println("Amount payable: Rs. " + payable.amountPayable());
        System.out.println("Channel: " + notifiable.channel());
        notifiable.sendNotification("Your consultation bill is ready.");
    }
}
