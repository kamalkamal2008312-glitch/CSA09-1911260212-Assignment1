# Assignment 1 – Written Answers (Q1–Q10)

**Student:** M.U. Kamal  
**Register Number:** 1911260212  
**Course:** CSA09 – Programming in Java  
**Scenario:** Community Health-Centre Appointment and Queue Management System

## Q1 – Analyse the problem and identify objects (4 marks)
Inputs: patient ID/name/age/category, doctor ID/specialisation/fee, appointment date/time/mode, emergency flag and subsidy eligibility.
Outputs: unique token, appointment confirmation or conflict message, next patient, consultation bill and daily summary.

| Entity/class | Attributes | Main operations / responsibility |
|---|---|---|
| Patient (abstract) | patientId, name, age, subsidyEligible | common patient data and priority contract |
| WalkInPatient | inherited patient data | priority for walk-in patients |
| AppointmentPatient | inherited patient data | appointment queue priority |
| EmergencyPatient | inherited patient data | highest queue priority |
| Doctor | doctorId, name, specialisation, consultationFee | stores doctor details |
| Appointment | patient, doctor, date, time, mode | represents a booked slot |
| Bill | patientId, originalFee, amountDue | calculates payable amount |
| HealthCentreService | patient registry, doctors, appointments, queue | coordinates operations |

Business rules and assumptions: token numbers are unique within a branch/day; a doctor cannot have two appointments at the same date and time; emergency patients are served first, then senior citizens (age >= 60), appointment patients and ordinary walk-ins. Equal priorities follow token order. A patient must be registered before booking. A 20% subsidy applies only to eligible patients. A missing slot is rejected with a clear message.

Each class models a separate entity or service responsibility. Separating them avoids placing scheduling, billing and patient data in one large class.

## Q2 – Select data types and represent data (4 marks)

| Data | Java type | Reason |
|---|---|---|
| Patient ID | String | may contain letters and leading zeroes |
| Age | int | whole-number years |
| Appointment date | LocalDate | date-aware validation |
| Appointment time | LocalTime | time-aware slot comparison |
| Token number | int | sequential whole number |
| Consultation fee | BigDecimal for billing; double at Doctor input | decimal currency calculation |
| Payment status | enum or String | limited status values |

Array design: Doctor[] doctors can store doctor objects. A jagged array String[][] timeSlots can store different slot counts per doctor, for example {{09:00,09:30},{10:00,10:30,11:00}}. A waiting list can use Patient[][] waitingLists, with one row per doctor/queue group, or a dynamic List when the number of patients is not fixed.

Sample representation: int[] tokens = {101, 102, 103}; and String[][] timeSlots = {{09:00,09:30},{10:00,10:30}}.

Validate blank IDs, age range 0–120, non-negative fees, valid date/time and duplicate slots. Convert text input with Integer.parseInt and handle NumberFormatException. int token overflow is possible in a very long-running system; use long or a database sequence in production. Binary floating-point can introduce currency rounding, so Bill uses BigDecimal.

## Q3 – Decision and iteration logic (4 marks)

### (a) Allocate next available appointment slot

    ALGORITHM AllocateSlot(doctor, requestedDate, requestedTime)
        IF doctor is not registered THEN
            RETURN Doctor not found
        END IF
        IF requestedDate is before today THEN
            RETURN Invalid date
        END IF
        FOR EACH appointment IN appointments
            IF appointment.doctor = doctor AND appointment.date = requestedDate AND appointment.time = requestedTime THEN
                RETURN Slot unavailable
            END IF
        END FOR
        CREATE appointment
        ADD appointment to appointments
        RETURN Appointment confirmed
    END ALGORITHM

### (b) Select next patient

    ALGORITHM SelectNextPatient(waitingQueue)
        IF waitingQueue is empty THEN
            RETURN No patients waiting
        END IF
        SET selected = first patient
        FOR EACH patient IN waitingQueue
            IF patient.priority is higher than selected.priority THEN
                SET selected = patient
            ELSE IF priorities are equal AND patient.token < selected.token THEN
                SET selected = patient
            END IF
        END FOR
        REMOVE selected from waitingQueue
        RETURN selected
    END ALGORITHM

if–else handles slot and priority decisions. switch is suitable for selecting menu actions or patient categories. break exits a loop when a match is found; continue skips an invalid candidate; return exits a method with a result. The loops terminate after all appointments/patients have been checked. Empty queues, past dates and no available slots are explicit boundary cases.

## Q4 – Classes, objects and constructors (4 marks)

Patient is an abstract superclass. WalkInPatient, AppointmentPatient and EmergencyPatient extend it. Doctor stores doctor details. Appointment composes references to one patient and one doctor with a date, time and mode. Bill refers to a patient ID and fee values.

Constructors validate required fields so an invalid object is not created. Patient has overloaded constructors and uses this to distinguish fields from parameters. Subclass constructors call super(...) to initialise common patient data. Example:

    Patient p = new WalkInPatient("P10", "Anu", 28, true);
    Doctor d = new Doctor("D10", "Dr. Kumar", "General Medicine", 450.00);
    Appointment a = new Appointment(p, d, LocalDate.now().plusDays(1), LocalTime.of(9, 30));
    Bill b = new Bill(p, d);

The classes are implemented under src/model/.

## Q5 – Static members and object life cycle (4 marks)

nextToken and registeredPatientCount are class-level values because they are shared by service instances in this simple single-process demonstration. Static methods can read the registered count without creating a service object. Static state is not automatically safe for multiple branches: two branches need independent token sequences and counts, and concurrent updates need synchronisation. A production design should keep counters per branch/day in a database with a unique constraint or atomic sequence.

An object is created using new; variables hold references to objects. An object remains reachable while an active reference can access it. When no reachable references remain, it becomes eligible for garbage collection. Java does not guarantee the exact time at which garbage collection occurs.

## Q6 – Inheritance hierarchy and UML (4 marks)

    <<abstract>> Patient
       patientId, name, age, subsidyEligible
          |
          +-- WalkInPatient : calculatePriority()
          +-- AppointmentPatient : calculatePriority()
          +-- EmergencyPatient : calculatePriority()

The common identity and personal fields belong in Patient; subclasses provide their own calculatePriority() implementation. Constructor execution begins with the superclass constructor through super(...), then initialises subclass-specific state. Inheritance is appropriate for these distinct patient types. If priority were a temporary, changeable attribute, composition with a PriorityPolicy object would be more flexible than creating many subclasses.

## Q7 – Overriding and polymorphism (4 marks)

calculatePriority() is declared abstract in Patient and overridden in each patient subclass using @Override. Runtime polymorphism is shown by storing different patient objects in a Patient[] and calling the same method:

    Patient[] queue = {
        new WalkInPatient("P1", "Rani", 30),
        new AppointmentPatient("P2", "Mohan", 40),
        new EmergencyPatient("P3", "Devi", 50)
    };
    for (Patient p : queue) {
        System.out.println(p.calculatePriority());
    }

The method call is dynamically dispatched to the actual object's implementation. Compile-time overloading is shown by constructors with different parameter lists in Patient and Appointment. @Override lets the compiler verify an override. final prevents a method/class from being overridden/extended. equals() compares patient identity by ID, and hashCode() uses the same ID so hash-based collections behave consistently.

## Q8 – Abstraction and interfaces (4 marks)

Patient is abstract because a generic patient should not be instantiated without a category-specific priority rule. Notifiable defines a notification contract and provides a default channel() method and static message validator. Payable defines amountPayable() for billable objects. Bill implements Payable, keeping billing behaviour behind an interface. A class can implement multiple interfaces, for example a future PaymentReceipt implements Payable, Notifiable can calculate an amount and send a receipt notification. Interfaces allow new notification/payment methods without changing the scheduling service.

## Q9 – Encapsulation, packages and validation (6 marks)

The project is divided into model, service and application packages. Model fields are private and exposed through read-only getters; constructors and service methods validate values. The application package contains only the entry point. Public classes/methods form the supported API; private fields prevent outside code from changing IDs, age, fee or appointment details directly.

Validation rejects blank IDs/names, ages outside 0–120, negative/non-finite fees, null appointment fields, unregistered patients/doctors, past dates and duplicate doctor/date/time slots. The service controls updates and appointment creation. This prevents inconsistent state such as two patients occupying the same doctor's slot.

## Q10 – Integration, testing and adaptation (12 marks)

The prototype integrates patient registration, token allocation, doctor registration, appointment booking, priority queue handling, bill generation and a daily summary. HealthCentreApp demonstrates the main flow.

Test plan (expected outcomes):

| Test | Input / condition | Expected result |
|---|---|---|
| T1 | Register valid walk-in | Patient stored and token returned |
| T2 | Register duplicate patient ID | Reject with duplicate-ID message |
| T3 | Book future free doctor slot | Appointment confirmed |
| T4 | Book same doctor/date/time again | Reject slot conflict |
| T5 | Book a date before today | Reject invalid date |
| T6 | Queue emergency + senior + walk-in | Emergency served first |
| T7 | Empty waiting queue | Return no patient (null) |
| T8 | Eligible patient, fee ₹500 | Bill ₹400 after 20% subsidy |
| T9 | Negative doctor fee | Reject invalid fee |
| T10 | Tele-consultation mode | Appointment stores TELE_CONSULTATION |

New requirement impact: tele-consultation affects Appointment, which now stores a Mode enum (IN_PERSON or TELE_CONSULTATION). Subsidised fees affect Patient eligibility and Bill calculation. HealthCentreService accepts appointment mode and uses the same booking validation for either mode. Existing in-person constructors remain available, preserving compatibility.

Decision: retain the original patient/doctor/service model and extend it rather than redesigning it. The mode is an attribute of an appointment, not a new patient type. Subsidy is a billing policy/eligibility property, not a separate doctor or appointment class. This limits changes to the affected classes and keeps scheduling logic stable.

Evidence and limitations: the table gives expected outcomes and is not a claim that all tests were executed. Compile and run the application and each test on your machine; record actual results and screenshots/logs before submission. The prototype uses in-memory collections and simplified fees/priority rules. It does not persist records, authenticate staff, process real payments or protect medical data. Multi-branch token generation needs branch-scoped persistent counters and concurrency control.

## Conclusion

The design applies Java fundamentals and object-oriented principles using separate model, service and application packages. Encapsulation and validation protect object state; inheritance and polymorphism represent patient categories; interfaces support extension; and the integrated service handles registration, appointments, queues and billing. The tele-consultation and subsidy requirements are added with limited changes. A database, authentication, concurrency control and real payment integration are future improvements.