import java.math.BigDecimal;

public class InterfaceDemo {
    interface Payable { BigDecimal amountPayable(); }
    interface Notifiable {
        default String channel() { return "SMS"; }
        void sendNotification(String message);
    }
    static class Bill implements Payable, Notifiable {
        BigDecimal amount;
        Bill(BigDecimal amount) { this.amount=amount; }
        public BigDecimal amountPayable() { return amount; }
        public void sendNotification(String message) {
            System.out.println("Notification (" + channel() + "): " + message);
        }
    }
    public static void main(String[] args) {
        Bill bill = new Bill(new BigDecimal("500.00"));
        Payable payable = bill;
        Notifiable notifiable = bill;
        System.out.println("Amount payable: Rs. " + payable.amountPayable());
        System.out.println("Channel: " + notifiable.channel());
        notifiable.sendNotification("Your consultation bill is ready.");
    }
}