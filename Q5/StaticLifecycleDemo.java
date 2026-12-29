import model.WalkInPatient;
import service.HealthCentreService;

public class StaticLifecycleDemo {
    public static void main(String[] args) {
        HealthCentreService firstBranch = new HealthCentreService("BRANCH-A");
        HealthCentreService secondBranch = new HealthCentreService("BRANCH-B");

        int firstToken = firstBranch.registerPatient(
                new WalkInPatient("A01", "Arun", 30));
        int secondToken = secondBranch.registerPatient(
                new WalkInPatient("B01", "Bala", 35));

        System.out.println("Branch A token: " + firstToken);
        System.out.println("Branch B token: " + secondToken);
        System.out.println("Shared registered count: "
                + HealthCentreService.getRegisteredPatientCount());

        Object reference = new WalkInPatient("TEMP", "Temporary", 20);
        System.out.println("Object referenced: " + reference);
        reference = null;
        System.out.println("Reference cleared; object may now become eligible for garbage collection.");
    }
}
