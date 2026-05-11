import java.util.ArrayList;
import java.util.Scanner;

class Patient {

    String name;
    int age;
    String[] symptoms;
    String diagnosis;
    String doctor;
    String medicine;

    // List to store all patients
    static ArrayList<Patient> patients = new ArrayList<>();

    // Constructor
    Patient(String name, int age, String[] symptoms) {
        this.name = name;
        this.age = age;
        this.symptoms = symptoms;
    }

    // Display patient information
    void displayInfo() {

        System.out.println("\n--------------------------------");
        System.out.println("Patient Name : " + name);
        System.out.println("Patient Age : " + age);

        System.out.print("Patient Symptoms : ");
        for (String symptom : symptoms) {
            System.out.print(symptom + " ");
        }

        System.out.println("\nDiagnosis : " + diagnosis);
        System.out.println("Doctor Assigned : " + doctor);
        System.out.println("Medicine : " + medicine);
        System.out.println("--------------------------------");
    }

    // Add patient
    static void addPatient(Patient patient) {
        patients.add(patient);
        diagnosePatient(patient);
    }

    // Diagnose patient based on symptoms
    static void diagnosePatient(Patient patient) {

        int feverCount = 0;
        int coughCount = 0;
        int headacheCount = 0;
        int stomachacheCount = 0;

        for (String symptom : patient.symptoms) {

            String s = symptom.toLowerCase().trim();

            if (s.contains("fever"))
                feverCount++;

            if (s.contains("cough"))
                coughCount++;

            if (s.contains("headache"))
                headacheCount++;

            if (s.contains("stomachache"))
                stomachacheCount++;
        }

        // Diagnosis rules

        if (feverCount > 0 && coughCount > 0 && headacheCount > 0) {

            patient.diagnosis = "Influenza Flu";
            patient.doctor = "Dr. B.R. Ambedkar";
            patient.medicine = "Paracetamol, Cough Syrup, Anti-bacterial Tablets";

        } else if (stomachacheCount > 0) {

            patient.diagnosis = "Food Poisoning";
            patient.doctor = "Dr. S.B. Sharma";
            patient.medicine = "Antacid, Digestion Tablets";

        } else if (headacheCount > 0 && feverCount > 0) {

            patient.diagnosis = "Common Cold";
            patient.doctor = "Dr. R.K. Mehta";
            patient.medicine = "Crocin, Panch Sudharak Vati";

        } else if (coughCount > 0) {

            patient.diagnosis = "Cough";
            patient.doctor = "Dr. B.R. Ambedkar";
            patient.medicine = "Cough Syrup";

        } else if (headacheCount > 0) {

            patient.diagnosis = "Mild Headache";
            patient.doctor = "Dr. S.B. Sharma";
            patient.medicine = "Paracetamol 500mg";

        } else if (feverCount > 0) {

            patient.diagnosis = "Mild Fever";
            patient.doctor = "Dr. S.B. Sharma";
            patient.medicine = "Crocin";

        } else {

            patient.diagnosis = "General Checkup Required";
            patient.doctor = "Dr. General Physician";
            patient.medicine = "Basic Health Monitoring";
        }
    }

    // Display all patients
    static void displayAllPatients() {

        if (patients.isEmpty()) {

            System.out.println("\nNo patient data available.");
            return;
        }

        System.out.println("\n======= Patients in Hospital System =======");

        for (Patient patient : patients) {
            patient.displayInfo();
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Hospital Management System =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Patient Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Patient Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter number of symptoms: ");
                    int n = scanner.nextInt();
                    scanner.nextLine();

                    String[] symptoms = new String[n];

                    for (int i = 0; i < n; i++) {

                        System.out.print("Enter symptom " + (i + 1) + ": ");
                        symptoms[i] = scanner.nextLine();
                    }

                    Patient patient = new Patient(name, age, symptoms);

                    Patient.addPatient(patient);

                    System.out.println("\nPatient added successfully!");

                    break;

                case 2:

                    Patient.displayAllPatients();

                    break;

                case 3:

                    System.out.println("Exiting Hospital System...");
                    scanner.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}
/*# Hospital Management System Using Java

The given Java program implements a simple **Hospital Management System** that stores patient information, diagnoses diseases based on symptoms, assigns doctors, and suggests medicines. The program uses concepts of:

* Classes and Objects
* Arrays
* ArrayList
* Conditional Statements
* Loops
* Methods
* Scanner for user input

The system allows the user to:

1. Add patient details
2. Diagnose patients automatically
3. Display all patient records

---

# Concept of Hospital Management System

A Hospital Management System is software used to manage patient records and medical information. In this program, the system performs basic diagnosis by checking patient symptoms.

The diagnosis process is rule-based:

* Fever → Mild Fever
* Fever + Cough + Headache → Influenza Flu
* Stomachache → Food Poisoning
* Cough → Cough
* Headache → Mild Headache

The program then assigns:

* Diagnosis
* Doctor
* Medicine

---

# Class: `Patient`

The `Patient` class stores all patient-related information.

---

# Data Members Used

---

# 1. Patient Name

```java id="4x7x9f"
String name;
```

Stores patient name.

Example:

```text id="wcy2rk"
Pranav
```

---

# 2. Patient Age

```java id="q0tkx4"
int age;
```

Stores patient age.

---

# 3. Symptoms Array

```java id="3yw87u"
String[] symptoms;
```

Stores all symptoms entered by the user.

Example:

```text id="1vq6mk"
["fever", "cough", "headache"]
```

---

# 4. Diagnosis

```java id="lzw2bc"
String diagnosis;
```

Stores diagnosed disease.

---

# 5. Doctor

```java id="mjlwmr"
String doctor;
```

Stores assigned doctor name.

---

# 6. Medicine

```java id="vx9x6f"
String medicine;
```

Stores prescribed medicines.

---

# 7. ArrayList for Storing Patients

```java id="jlwm89"
static ArrayList<Patient> patients = new ArrayList<>();
```

Stores all patient objects dynamically.

`ArrayList` is used because:

* Size can increase dynamically
* Easy to store multiple patient records

---

# Constructor Explanation

```java id="nqgq0k"
Patient(String name, int age, String[] symptoms)
```

The constructor initializes:

* Name
* Age
* Symptoms

Example:

```java id="jlwmf2"
Patient p = new Patient("Pranav", 20, symptoms);
```

---

# Function: `displayInfo()`

```java id="jlwm08"
void displayInfo()
```

Displays complete patient information:

* Name
* Age
* Symptoms
* Diagnosis
* Doctor
* Medicine

---

# Function: `addPatient()`

```java id="2i0q3x"
static void addPatient(Patient patient)
```

This function:

1. Adds patient to ArrayList
2. Calls diagnosis function

```java id="jlwm1a"
patients.add(patient);
```

---

# Function: `diagnosePatient()`

```java id="5jlwmk"
static void diagnosePatient(Patient patient)
```

This function checks symptoms and assigns:

* Disease
* Doctor
* Medicine

---

# Symptom Counters

```java id="jlwm7t"
int feverCount = 0;
int coughCount = 0;
int headacheCount = 0;
int stomachacheCount = 0;
```

These variables count occurrences of symptoms.

---

# Checking Symptoms

```java id="jlwmr4"
for (String symptom : patient.symptoms)
```

The loop checks each symptom.

Example:

```java id="jlwmu8"
if (s.contains("fever"))
```

If fever exists:

* `feverCount++`

---

# Diagnosis Rules

---

# Case 1: Influenza Flu

```java id="jlwm2z"
if (feverCount > 0 && coughCount > 0 && headacheCount > 0)
```

Diagnosis:

```text id="jlwm6n"
Influenza Flu
```

Doctor:

```text id="jlwmv1"
Dr. B.R. Ambedkar
```

Medicine:

```text id="jlwmg7"
Paracetamol, Cough Syrup, Anti-bacterial Tablets
```

---

# Case 2: Food Poisoning

```java id="jlwmv4"
else if (stomachacheCount > 0)
```

Diagnosis:

```text id="jlwm5p"
Food Poisoning
```

---

# Case 3: Common Cold

```java id="0xjlwm"
else if (headacheCount > 0 && feverCount > 0)
```

Diagnosis:

```text id="jlwmn9"
Common Cold
```

---

# Case 4: Cough

```java id="jlwmd8"
else if (coughCount > 0)
```

Diagnosis:

```text id="jlwm0q"
Cough
```

---

# Case 5: Mild Headache

```java id="jlwmt2"
else if (headacheCount > 0)
```

Diagnosis:

```text id="wjglwm"
Mild Headache
```

---

# Case 6: Mild Fever

```java id="jlwm3m"
else if (feverCount > 0)
```

Diagnosis:

```text id="jlwm81"
Mild Fever
```

---

# Default Case

```java id="qjlwm"
else
```

If no known symptoms exist:

```text id="2jlwm"
General Checkup Required
```

---

# Function: `displayAllPatients()`

```java id="jlwmw3"
static void displayAllPatients()
```

Displays all patient records stored in ArrayList.

If no patients exist:

```java id="jlwmn4"
if (patients.isEmpty())
```

prints:

```text id="jlwm4b"
No patient data available.
```

---

# Main Method

```java id="6jlwm"
public static void main(String[] args)
```

Execution starts here.

---

# Menu Driven System

The program continuously shows:

```text id="jlwmf8"
1. Add Patient
2. Display All Patients
3. Exit
```

using:

```java id="jlwmj0"
while(true)
```

---

# Adding Patient

User enters:

* Name
* Age
* Number of symptoms
* Symptoms

Example:

```text id="jlwmp9"
Name = Pranav
Age = 20
Symptoms = fever, cough, headache
```

The patient object is created:

```java id="jlwm9f"
Patient patient = new Patient(name, age, symptoms);
```

Then added to system:

```java id="6xjlwm"
Patient.addPatient(patient);
```

---

# Dry Run of Program

---

# Step 1: Program Starts

Output:

```text id="jlwmx7"
===== Hospital Management System =====
1. Add Patient
2. Display All Patients
3. Exit
```

---

# Step 2: User Selects Add Patient

Input:

```text id="jlwmn1"
1
```

---

# Step 3: User Enters Patient Details

```text id="jlwmq7"
Enter Patient Name: Pranav
Enter Patient Age: 20
Enter number of symptoms: 3
```

Symptoms:

```text id="jlwmv8"
fever
cough
headache
```

---

# Step 4: Diagnosis Process

Counters become:

```text id="1xjlwm"
feverCount = 1
coughCount = 1
headacheCount = 1
```

Condition matched:

```text id="jlwm7p"
Influenza Flu
```

Doctor assigned:

```text id="jlwmk8"
Dr. B.R. Ambedkar
```

Medicine:

```text id="9xjlwm"
Paracetamol, Cough Syrup, Anti-bacterial Tablets
```

---

# Step 5: Display Patient Records

Output:

```text id="6jlwmv"
--------------------------------
Patient Name : Pranav
Patient Age : 20
Patient Symptoms : fever cough headache

Diagnosis : Influenza Flu
Doctor Assigned : Dr. B.R. Ambedkar
Medicine : Paracetamol, Cough Syrup, Anti-bacterial Tablets
--------------------------------
```

---

# Time Complexity

## Adding Patient

Diagnosis checks all symptoms once.

If:

* `n` = number of symptoms

Then:

Time\ Complexity=O(n)

---

# Display All Patients

If:

* `p` = number of patients

Then:

Time\ Complexity=O(p)

---

# Space Complexity

The program stores all patient records in ArrayList.

If:

* `p` = number of patients

Then:

Space\ Complexity=O(p)

---

# Advantages of This System

1. Simple patient management
2. Automatic diagnosis
3. Dynamic patient storage using ArrayList
4. Easy menu-driven interaction
5. Rule-based medical suggestions

---

# Limitations

1. Diagnosis is rule-based only
2. No database storage
3. No advanced medical analysis
4. Limited symptoms supported

---

# Applications

* Small clinic management
* Hospital record systems
* Medical training projects
* Java mini-projects
* Patient diagnosis simulation

---

# Conclusion

The given Java program successfully implements a simple Hospital Management System using Java concepts such as classes, ArrayList, loops, arrays, and conditional statements. The system stores patient information, diagnoses diseases based on symptoms, assigns doctors, and suggests medicines. The program demonstrates the practical use of object-oriented programming and basic healthcare management logic.
