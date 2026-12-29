package model;

import java.util.Objects;

public abstract class Patient {
    private final String patientId;
    private final String name;
    private final int age;
    private final boolean subsidyEligible;

    protected Patient(String patientId, String name, int age) {
        this(patientId, name, age, false);
    }

    protected Patient(String patientId, String name, int age, boolean subsidyEligible) {
        if (patientId == null || patientId.isBlank()) throw new IllegalArgumentException("Patient ID cannot be blank");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Patient name cannot be blank");
        if (age < 0 || age > 120) throw new IllegalArgumentException("Age must be between 0 and 120");
        this.patientId = patientId.trim();
        this.name = name.trim();
        this.age = age;
        this.subsidyEligible = subsidyEligible;
    }

    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public boolean isSubsidyEligible() { return subsidyEligible; }
    public abstract int calculatePriority();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Patient other)) return false;
        return patientId.equals(other.patientId);
    }

    @Override
    public int hashCode() { return Objects.hash(patientId); }

    @Override
    public String toString() { return patientId + " - " + name + " (age " + age + ")"; }
}
