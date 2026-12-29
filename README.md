# CSA09 – Programming in Java | Assignment 1 (CO1)

**Student:** M.U. Kamal  
**Register Number:** 1911260212  
**Course:** CSA09 – Programming in Java  
**Scenario:** Community Health-Centre Appointment and Queue Management System  
**Java version:** Java 17 or later

## Repository structure

- `docs/Assignment_Answers.md` – written answers for Q1–Q10, design reasoning, pseudocode, UML and test plan.
- `src/model/` – patient, doctor, appointment and bill domain classes.
- `src/service/` – registration, appointment, queue and billing rules.
- `src/application/` – console application entry point and executable test harness (`HealthCentreTests`).
- `Q1` … `Q10` – question-wise explanations, runnable Java demonstrations where applicable, sample data and test cases.
- `.github/workflows/java-check.yml` – GitHub Actions workflow that compiles all source files and runs the application, test harness and question-wise demonstrations.

## Compile and run

From the repository root:

```bash
find src Q2 Q3 Q4 Q5 Q6 Q7 Q8 Q9 -name '*.java' -print0 | xargs -0 javac -d out
java -cp out application.HealthCentreApp
java -cp out application.HealthCentreTests
java -cp out DataRepresentationDemo
java -cp out QueueAndSlotLogicDemo
java -cp out ObjectConstructionDemo
java -cp out StaticLifecycleDemo
java -cp out InheritanceDemo
java -cp out PolymorphismDemo
java -cp out InterfaceDemo
java -cp out ValidationDemo
```

Use JDK 17 or later. The application is console-based and uses sample in-memory data; it does not require a database. Question-wise demo programs are also compiled and run by the GitHub Actions workflow.

## Question-wise results

| Question | Coverage |
|---|---|
| Q1 | Problem analysis, classes, responsibilities and business rules |
| Q2 | Data types, arrays, validation and precision risks |
| Q3 | SIMATS-style pseudocode, decisions and loops |
| Q4 | Classes, constructors, object relationships and validation |
| Q5 | Static members, references, lifetime and multi-branch limits |
| Q6 | Patient inheritance hierarchy and UML |
| Q7 | Overriding, overloading and runtime polymorphism |
| Q8 | Abstract class and multiple interfaces |
| Q9 | Packages, access control, encapsulation and validation |
| Q10 | Integrated prototype, tele-consultation, subsidy extension and test plan |

## Important execution/evidence note

An executable test harness is provided. Run it with the command above and retain the actual terminal output as evidence. The source and test cases are provided for learning and verification. Compile and run them on your own computer, record the actual output, and add your own screenshots or terminal logs under the relevant Q folders before submission. Do not report an expected result as an executed result. Explain the design and code during the viva.

## Design assumptions

- Token numbers are unique within one centre branch and business day.
- Appointment slots are identified by doctor, date and time; one doctor cannot have two appointments in the same slot.
- Emergency cases receive the highest queue priority, followed by senior citizens, then appointment patients, then ordinary walk-ins.
- Equal-priority patients are served in registration order.
- Standard consultation fee is set by the doctor; eligible patients receive a 20% subsidy.
- Tele-consultation is represented as an appointment mode and reuses the same scheduling and billing rules.
- This is an educational prototype, not a production medical record or payment system.
