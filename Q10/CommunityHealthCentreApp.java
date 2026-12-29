import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class CommunityHealthCentreApp {
    static class Patient {
        String id, name, type; int age, priority, token; boolean subsidyEligible;
        Patient(String id,String name,int age,String type,int priority,boolean eligible) {
            if(id==null||id.isBlank()||name==null||name.isBlank()||age<0)
                throw new IllegalArgumentException("Invalid patient details");
            this.id=id; this.name=name; this.age=age; this.type=type;
            this.priority=priority; this.subsidyEligible=eligible;
        }
    }
    static class Doctor {
        String id,name,specialization; BigDecimal fee;
        Doctor(String id,String name,String specialization,String fee) {
            this.id=id; this.name=name; this.specialization=specialization;
            this.fee=new BigDecimal(fee);
            if(this.fee.signum()<0) throw new IllegalArgumentException("Negative fee");
        }
    }
    static class Appointment {
        Patient patient; Doctor doctor; LocalDate date; LocalTime time; String mode;
        Appointment(Patient p,Doctor d,LocalDate date,LocalTime time,String mode) {
            patient=p; doctor=d; this.date=date; this.time=time; this.mode=mode;
        }
    }
    static class HealthCentre {
        Map<String,Patient> patients=new LinkedHashMap<>();
        Map<String,Doctor> doctors=new LinkedHashMap<>();
        List<Appointment> appointments=new ArrayList<>();
        PriorityQueue<Patient> queue=new PriorityQueue<>(
            Comparator.comparingInt((Patient p)->p.priority).thenComparingInt(p->p.token));
        int nextToken=101;
        int register(Patient p) {
            if(patients.containsKey(p.id)) throw new IllegalArgumentException("Duplicate patient ID");
            p.token=nextToken++; patients.put(p.id,p); queue.add(p); return p.token;
        }
        void addDoctor(Doctor d) { doctors.put(d.id,d); }
        void book(Patient p,Doctor d,LocalDate date,LocalTime time,String mode) {
            if(!patients.containsKey(p.id)) throw new IllegalArgumentException("Patient not registered");
            if(!doctors.containsKey(d.id)) throw new IllegalArgumentException("Doctor not found");
            if(date.isBefore(LocalDate.now())) throw new IllegalArgumentException("Past date not allowed");
            for(Appointment a:appointments)
                if(a.doctor.id.equals(d.id)&&a.date.equals(date)&&a.time.equals(time))
                    throw new IllegalArgumentException("Doctor slot already booked");
            appointments.add(new Appointment(p,d,date,time,mode));
        }
        Patient serveNext() { return queue.poll(); }
        BigDecimal bill(Patient p,Doctor d) {
            return p.subsidyEligible ? d.fee.multiply(new BigDecimal("0.80")) : d.fee;
        }
    }
    public static void main(String[] args) {
        HealthCentre centre=new HealthCentre();
        Doctor doctor=new Doctor("D01","Dr. Meena","General Medicine","500.00");
        centre.addDoctor(doctor);
        Patient walkIn=new Patient("P001","Arun",32,"Walk-in",4,true);
        Patient senior=new Patient("P002","Lakshmi",67,"Appointment",2,false);
        Patient emergency=new Patient("P003","Ravi",45,"Emergency",1,false);
        System.out.println("Token for Arun: "+centre.register(walkIn));
        System.out.println("Token for Lakshmi: "+centre.register(senior));
        System.out.println("Token for Ravi: "+centre.register(emergency));
        centre.book(walkIn,doctor,LocalDate.now().plusDays(1),LocalTime.of(10,0),"TELE_CONSULTATION");
        System.out.println("Appointment booked: "+walkIn.name+" with "+doctor.name);
        System.out.println("Mode: TELE_CONSULTATION");
        System.out.println("Next patient in queue: "+centre.serveNext().name);
        System.out.println("Bill for "+walkIn.name+": Rs. "+centre.bill(walkIn,doctor));
        System.out.println("Registered patients: "+centre.patients.size());
        System.out.println("Appointments: "+centre.appointments.size());
    }
}