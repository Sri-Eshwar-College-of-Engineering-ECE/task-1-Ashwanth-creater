package HealthCare.main;

import HealthCare.model.Patient;
import HealthCare.service.PatientService;
import HealthCare.util.IdGenerator;

import java.util.Scanner;

public class HealthcarePortal {

    private static Scanner sc = new Scanner(System.in);
    private static PatientService service = new PatientService();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== Healthcare Patient Portal =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void register() {
        String id = IdGenerator.generateId();
        System.out.println("Generated Patient ID: " + id);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Create Password: ");
        String password = sc.nextLine();

        Patient patient = new Patient(id, name, age, password);
        patient.addMedicalRecord("Initial Checkup - Normal");

        if (service.registerPatient(patient)) {
            System.out.println("Registration Successful!");
        } else {
            System.out.println("Registration Failed!");
        }
    }

    private static void login() {
        System.out.print("Enter Patient ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        Patient patient = service.login(id, password);

        if (patient != null) {
            System.out.println("Login Successful!");
            patientMenu(patient);
        } else {
            System.out.println("Invalid Credentials!");
        }
    }

    private static void patientMenu(Patient patient) {
        while (true) {
            System.out.println("\nWelcome " + patient.getName());
            System.out.println("1. View Records");
            System.out.println("2. Book Appointment");
            System.out.println("3. View Appointments");
            System.out.println("4. Logout");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    patient.getMedicalRecords().forEach(System.out::println);
                    break;
                case 2:
                    System.out.print("Enter Appointment Details: ");
                    String appt = sc.nextLine();
                    patient.addAppointment(appt);
                    System.out.println("Appointment Booked!");
                    break;
                case 3:
                    patient.getAppointments().forEach(System.out::println);
                    break;
                case 4:
                    return;
            }
        }
    }
}