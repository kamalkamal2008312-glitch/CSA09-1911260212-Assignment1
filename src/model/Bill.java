package model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Bill implements Payable, Notifiable {
    private final String patientId;
    private final BigDecimal originalFee;
    private final BigDecimal amountDue;

    public Bill(Patient patient, Doctor doctor) {
        if (patient == null || doctor == null) throw new IllegalArgumentException("Patient and doctor are required");
        this.patientId = patient.getPatientId();
        this.originalFee = BigDecimal.valueOf(doctor.getConsultationFee()).setScale(2, RoundingMode.HALF_UP);
        BigDecimal discount = patient.isSubsidyEligible() ? new BigDecimal("0.20") : BigDecimal.ZERO;
        this.amountDue = originalFee.multiply(BigDecimal.ONE.subtract(discount)).setScale(2, RoundingMode.HALF_UP);
    }

    public String getPatientId() { return patientId; }
    public BigDecimal getOriginalFee() { return originalFee; }
    public BigDecimal getAmountDue() { return amountDue; }
    @Override public BigDecimal amountPayable() { return amountDue; }
    public String getPaymentStatus() { return "PENDING"; }
    @Override public void sendNotification(String message) {
        if (!Notifiable.isMessageValid(message)) throw new IllegalArgumentException("Message cannot be blank");
        System.out.println("Bill notification for " + patientId + ": " + message);
    }
}
