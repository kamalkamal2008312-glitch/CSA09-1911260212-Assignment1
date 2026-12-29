package model;

public class Doctor {
    private final String doctorId;
    private final String name;
    private final String specialization;
    private final double consultationFee;

    public Doctor(String doctorId, String name, String specialization, double consultationFee) {
        if (doctorId == null || doctorId.isBlank()) throw new IllegalArgumentException("Doctor ID cannot be blank");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Doctor name cannot be blank");
        if (specialization == null || specialization.isBlank()) throw new IllegalArgumentException("Specialization cannot be blank");
        if (!Double.isFinite(consultationFee) || consultationFee < 0) throw new IllegalArgumentException("Fee cannot be negative");
        this.doctorId = doctorId.trim();
        this.name = name.trim();
        this.specialization = specialization.trim();
        this.consultationFee = consultationFee;
    }

    public String getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public double getConsultationFee() { return consultationFee; }
}
