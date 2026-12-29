import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class QueueAndSlotLogicDemo {
    record Slot(String doctorId, LocalDate date, LocalTime time) {}
    record QueuePatient(String id, String name, int priority, int token) {}

    static boolean isSlotAvailable(List<Slot> slots, Slot requested) {
        if (requested.date().isBefore(LocalDate.now())) return false;
        for (Slot slot : slots) {
            if (slot.doctorId().equals(requested.doctorId())
                    && slot.date().equals(requested.date())
                    && slot.time().equals(requested.time())) {
                return false;
            }
        }
        return true;
    }

    static QueuePatient selectNext(List<QueuePatient> queue) {
        return queue.stream()
                .min(Comparator.comparingInt(QueuePatient::priority)
                        .thenComparingInt(QueuePatient::token))
                .orElse(null);
    }

    public static void main(String[] args) {
        List<Slot> slots = new ArrayList<>();
        Slot request = new Slot("D01", LocalDate.now().plusDays(1), LocalTime.of(9, 0));
        if (isSlotAvailable(slots, request)) {
            slots.add(request);
            System.out.println("Appointment slot allocated");
        } else {
            System.out.println("No slot available");
        }

        List<QueuePatient> queue = List.of(
                new QueuePatient("P1", "Walk-in", 4, 101),
                new QueuePatient("P2", "Senior citizen", 2, 102),
                new QueuePatient("P3", "Emergency", 1, 103));
        QueuePatient next = selectNext(queue);
        System.out.println("Next patient: " + next.name());
    }
}
