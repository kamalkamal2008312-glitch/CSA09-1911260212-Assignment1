public class StaticLifecycleDemo {
    static class Centre {
        static int registeredCount = 0;
        String branchName;
        Centre(String branchName) { this.branchName = branchName; }
        void registerPatient() {
            registeredCount++;
            System.out.println("Patient registered at " + branchName);
        }
    }
    public static void main(String[] args) {
        Centre first = new Centre("BRANCH-A");
        Centre second = new Centre("BRANCH-B");
        first.registerPatient();
        second.registerPatient();
        System.out.println("Shared registered count: " + Centre.registeredCount);
        Object reference = new String("Temporary patient record");
        System.out.println("Object: " + reference);
        reference = null;
        System.out.println("Reference cleared; object may become eligible for garbage collection.");
    }
}