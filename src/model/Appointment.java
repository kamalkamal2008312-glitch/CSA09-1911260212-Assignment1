package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    public enum Mode { IN_PERSON, TELE_CONSULTATION }
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDate date;
    private final LocalTime time;
    private final Mode mode;

    public Appointment(Patient patient, Doctor doctor, LocalDate date, LocalTime time) {
        this(patient, doctor, date, time, Mode.IN_PERSON);
    }

    public Appointment(Patient patient, Doctor doctor, LocalDate date, LocalTime time, Mode mode) {
        if (patient == null || doctor == null || date == null || time == null || mode == null)
            throw new IllegalArgumentException("Appointment fields cannot be null");
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.time = time;
        this.mode = mode;
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }
    public Mode getMode() { return mode; }
}
