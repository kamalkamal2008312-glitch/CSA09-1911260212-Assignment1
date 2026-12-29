package model;

public class AppointmentPatient extends Patient {
    public AppointmentPatient(String id, String name, int age) { super(id, name, age); }
    public AppointmentPatient(String id, String name, int age, boolean subsidyEligible) {
        super(id, name, age, subsidyEligible);
    }
    @Override public int calculatePriority() { return getAge() >= 60 ? 2 : 3; }
}
