package com.java.ch02oops.relationships;

/**
 * Demonstrates Association using the Healthcare domain (Doctor and Patient):
 * two independent objects interacting during a consultation, with neither owning the other's lifecycle.
 */
public class AssociationHealthcareDemo {

    static class Doctor {
        private final String name;
        private final String specialty;

        Doctor(String name, String specialty) {
            this.name = name;
            this.specialty = specialty;
        }

        public void consult(Patient patient) {
            System.out.println("Dr. " + name + " (" + specialty + ") is consulting patient "
                    + patient.getName() + " (ID: " + patient.getPatientId() + ")");
        }
    }

    static class Patient {
        private final String patientId;
        private final String name;

        Patient(String patientId, String name) {
            this.patientId = patientId;
            this.name = name;
        }

        public String getPatientId() {
            return patientId;
        }

        public String getName() {
            return name;
        }
    }

    public static void main(String[] args) {
        Doctor doctor = new Doctor("Meera Nair", "Cardiology");
        Patient patient = new Patient("PAT-101", "Rohan Kulkarni");

        doctor.consult(patient);
    }
}
