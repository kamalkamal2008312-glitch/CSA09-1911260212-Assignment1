package service;

import model.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class HealthCentreService {
    private static int nextToken = 1;
    private static int registeredPatientCount = 0;
    private final String branchId;
    private final Map<String, Patient> patients = new LinkedHashMap<>();
    private final List<Doctor> doctors = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();
    private final List<QueueEntry> waitingQueue = new ArrayList<>();

    private record QueueEntry(Patient patient, int token) {}

    public HealthCentreService(String branchId) {
        if (branchId == null || branchId.isBlank()) throw new IllegalArgumentException("Branch ID required");
        this.branchId = branchId;
    }

    public void addDoctor(Doctor doctor) { doctors.add(Objects.requireNonNull(doctor)); }

    public int registerPatient(Patient patient) {
        Objects.requireNonNull(patient);
        if (patients.containsKey(patient.getPatientId())) throw new IllegalArgumentException("Duplicate patient ID");
        patients.put(patient.getPatientId(), patient);
        registeredPatientCount++;
        int token = nextToken++;
        waitingQueue.add(new QueueEntry(patient, token));
        return token;
    }

    public Appointment bookAppointment(Patient patient, Doctor doctor, LocalDate date,
                                       LocalTime time, Appointment.Mode mode) {
        if (!patients.containsKey(patient.getPatientId())) throw new IllegalArgumentException("Register patient first");
        if (!doctors.contains(doctor)) throw new IllegalArgumentException("Doctor is not registered at this branch");
        if (date.isBefore(LocalDate.now())) throw new IllegalArgumentException("Appointment date cannot be in the past");
        for (Appointment existing : appointments) {
            if (existing.getDoctor().getDoctorId().equals(doctor.getDoctorId())
                    && existing.getDate().equals(date) && existing.getTime().equals(time))
                throw new IllegalArgumentException("Doctor already has an appointment at this time");
        }
        Appointment appointment = new Appointment(patient, doctor, date, time, mode);
        appointments.add(appointment);
        return appointment;
    }

    public Patient serveNextPatient() {
        if (waitingQueue.isEmpty()) return null;
        waitingQueue.sort(Comparator
                .comparingInt((QueueEntry e) -> e.patient().calculatePriority())
                .thenComparingInt(QueueEntry::token));
        return waitingQueue.remove(0).patient();
    }

    public Bill generateBill(Patient patient, Doctor doctor) { return new Bill(patient, doctor); }
    public int getWaitingCount() { return waitingQueue.size(); }
    public int getAppointmentCount() { return appointments.size(); }
    public static int getRegisteredPatientCount() { return registeredPatientCount; }
    public String getBranchId() { return branchId; }

    public String dailySummary() {
        return "Branch: " + branchId + "\nRegistered patients (all service instances): " +
                registeredPatientCount + "\nAppointments: " + appointments.size() +
                "\nWaiting: " + waitingQueue.size();
    }
}
