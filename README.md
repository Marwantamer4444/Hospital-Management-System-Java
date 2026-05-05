# Hospital Management System

A Java-based Hospital Management System built as a data structures project. The application manages patients, appointments, billing records, waiting lists, and reports through both a console interface and a Swing GUI.

## Overview

This project demonstrates practical use of custom data structures in a healthcare management scenario. It includes patient registration, appointment scheduling, priority-based waiting lists, billing operations, and report generation.

## Features

- Add and search patients by ID
- Store patient medical history and visit records
- Schedule, cancel, and reschedule appointments
- Manage billing records and patient payments
- Generate patient, appointment, and revenue reports
- Display patients using Binary Search Tree traversal
- Maintain a priority-based waiting list using a custom queue
- Run the system using either:
  - Console menu interface
  - Java Swing graphical interface

## Project Structure

```text
.
├── docs/
│   └── Hospital_Management_System_Report.pdf
├── src/
│   └── hospital/
│       ├── app/
│       │   └── Main.java
│       ├── model/
│       │   ├── Appointment.java
│       │   ├── Billing.java
│       │   └── Patient.java
│       ├── service/
│       │   ├── PatientManagementSystem.java
│       │   ├── ReportGenerator.java
│       │   └── WaitingList.java
│       ├── structures/
│       │   ├── PatientBST.java
│       │   └── Queue.java
│       └── ui/
│           └── HospitalManagementGUI.java
└── README.md
```

## Package Responsibilities

| Package | Purpose |
| --- | --- |
| `hospital.app` | Console application entry point |
| `hospital.model` | Core entities such as patient, appointment, and billing |
| `hospital.service` | Business logic, reports, and waiting list operations |
| `hospital.structures` | Custom data structures used by the system |
| `hospital.ui` | Swing-based graphical user interface |

## Requirements

- Java JDK 8 or newer
- IntelliJ IDEA, VS Code, Eclipse, or any Java-compatible IDE

## Build

From the project root, compile all Java source files:

```powershell
javac -d out $(Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
```

## Run

Run the console application:

```powershell
java -cp out hospital.app.Main
```

Run the Swing GUI application:

```powershell
java -cp out hospital.ui.HospitalManagementGUI
```

## Main Menu Options

The console version supports:

1. Add Patient
2. Schedule Appointment
3. Cancel Appointment
4. Add Payment
5. Generate Report
6. Display Patients
7. Display Appointments
8. Display Billing Records
9. Display Waiting List
10. Generate Bill for a Patient
11. Reschedule Appointment
12. Update Contact Information
13. Search Patient
14. Exit

## Data Structures Used

- `PatientBST`: Binary Search Tree for storing and searching patients by patient ID.
- `Queue`: Custom priority queue implementation for appointments and waiting lists.
- `ArrayList`: Used for collections such as billing records, appointments, medical history, and visit records.

## Documentation

The full project report is available in:

```text
docs/Hospital_Management_System_Report.pdf
```

## Notes

- The project currently stores all data in memory.
- Data is reset when the application closes.
- The `out/` directory contains compiled files and is ignored by Git.

