package org.example;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("Sistema Médico con JPA\n");
        
        MedicalService medicalService = new MedicalService();
        
        try {
            medicalService.beginTransaction();
            createTestData(medicalService);
            medicalService.commitTransaction();
            executeAllQueries(medicalService);
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            medicalService.rollbackTransaction();
        } finally {
            medicalService.close();
        }
    }
    
    private static void createTestData(MedicalService medicalService) {
        System.out.println("Creando datos de prueba\n");
        
        Patient patient1 = new Patient("Juan", "Pérez", "juan.perez@email.com", "123-456-7890", 
                                     LocalDate.of(1985, 5, 15), "OSDE", "Av. Corrientes 1234");
        Patient patient2 = new Patient("María", "González", "maria.gonzalez@email.com", "098-765-4321", 
                                     LocalDate.of(1990, 8, 22), "Swiss Medical", "Av. Santa Fe 5678");
        Patient patient3 = new Patient("Carlos", "López", "carlos.lopez@email.com", "555-123-4567", 
                                     LocalDate.of(1978, 12, 3), "OSDE", "Av. Córdoba 9012");
        
        medicalService.savePatient(patient1);
        medicalService.savePatient(patient2);
        medicalService.savePatient(patient3);
        
        Doctor doctor1 = new Doctor("Dr. Ana", "Martínez", "ana.martinez@hospital.com", "111-222-3333", 
                                   "Cardiología", "MED12345", 15);
        Doctor doctor2 = new Doctor("Dr. Roberto", "Silva", "roberto.silva@hospital.com", "444-555-6666", 
                                   "Neurología", "MED67890", 20);
        
        medicalService.saveDoctor(doctor1);
        medicalService.saveDoctor(doctor2);
        
        Consultation consultation1 = new Consultation(
            LocalDateTime.of(2024, 1, 15, 10, 30), 
            "Hipertensión arterial", 
            "Dolor de cabeza, mareos", 
            "Control de presión arterial, dieta baja en sodio", 
            "Paciente con antecedentes familiares de hipertensión", 
            150.0, patient1, doctor1);
        
        Consultation consultation2 = new Consultation(
            LocalDateTime.of(2024, 1, 20, 14, 0), 
            "Migraña crónica", 
            "Dolor de cabeza intenso, fotofobia", 
            "Sumatriptán, reposo en habitación oscura", 
            "Episodios frecuentes de migraña", 
            200.0, patient2, doctor2);
        
        Consultation consultation3 = new Consultation(
            LocalDateTime.of(2024, 2, 5, 9, 15), 
            "Diabetes tipo 2", 
            "Sed excesiva, fatiga, visión borrosa", 
            "Metformina, control de glucosa, dieta", 
            "Nuevo diagnóstico de diabetes", 
            180.0, patient3, doctor1);
        
        Consultation consultation4 = new Consultation(
            LocalDateTime.of(2024, 2, 10, 16, 45), 
            "Ansiedad generalizada", 
            "Preocupación excesiva, insomnio", 
            "Terapia cognitivo-conductual, ejercicios de relajación", 
            "Paciente refiere estrés laboral", 
            120.0, patient1, doctor2);
        
        medicalService.saveConsultation(consultation1);
        medicalService.saveConsultation(consultation2);
        medicalService.saveConsultation(consultation3);
        medicalService.saveConsultation(consultation4);
        
        MedicalRecord record1 = new MedicalRecord(
            "Paciente con antecedentes familiares de hipertensión y diabetes. Control regular de presión arterial.",
            "O+", "Penicilina", "Hipertensión arterial", "María Pérez (esposa) - 111-222-3333", 
            "111-222-3333", LocalDate.of(2024, 1, 10), 175.0, 80.0, patient1);
        
        MedicalRecord record2 = new MedicalRecord(
            "Paciente con migrañas desde la adolescencia. Respuesta positiva al tratamiento con triptanes.",
            "A-", "Ninguna conocida", "Migraña crónica", "Carlos González (hermano) - 444-555-6666", 
            "444-555-6666", LocalDate.of(2024, 1, 5), 165.0, 60.0, patient2);
        
        medicalService.saveMedicalRecord(record1);
        medicalService.saveMedicalRecord(record2);
        
        Medication medication1 = new Medication(
            "Metformina", "Medicamento para el control de la diabetes tipo 2", 
            "500mg cada 12 horas", "Bayer", new BigDecimal("25.50"), true, 
            "Náuseas, diarrea", "Insuficiencia renal, acidosis láctica", "Metformina HCl");
        
        Medication medication2 = new Medication(
            "Sumatriptán", "Medicamento para el tratamiento de migrañas", 
            "50mg al inicio del ataque", "Pfizer", new BigDecimal("45.80"), true, 
            "Mareos, somnolencia", "Hipertensión no controlada, enfermedad coronaria", "Sumatriptán succinato");
        
        Medication medication3 = new Medication(
            "Ibuprofeno", "Antiinflamatorio no esteroideo", 
            "400mg cada 8 horas", "Bayer", new BigDecimal("8.90"), false, 
            "Malestar estomacal", "Úlcera péptica, insuficiencia renal", "Ibuprofeno");
        
        medicalService.saveMedication(medication1);
        medicalService.saveMedication(medication2);
        medicalService.saveMedication(medication3);
        
        patient1.addMedication(medication1);
        patient1.addMedication(medication3);
        patient2.addMedication(medication2);
        patient3.addMedication(medication1);
        
        System.out.println("Datos creados correctamente\n");
    }
    
    private static void executeAllQueries(MedicalService medicalService) {
        System.out.println("Ejecutando consultas requeridas\n");
        
        System.out.println("3. Pacientes mayores de 30 años:");
        List<Patient> patientsOver30 = medicalService.findPatientsOlderThan30();
        for (Patient patient : patientsOver30) {
            System.out.println("   - " + patient.getFirstName() + " " + patient.getLastName() + 
                             " (Edad: " + patient.getAge() + " años)");
        }
        System.out.println();
        
        System.out.println("4. Consultas del Dr. Ana Martínez (Cardióloga):");
        List<Doctor> doctors = medicalService.findAllDoctors();
        Doctor cardiologist = doctors.stream()
            .filter(d -> d.getFirstName().contains("Ana"))
            .findFirst()
            .orElse(null);
        
        if (cardiologist != null) {
            List<Consultation> consultationsByDoctor = medicalService.findConsultationsByDoctor(cardiologist.getId());
            for (Consultation consultation : consultationsByDoctor) {
                System.out.println("   - " + consultation.getConsultationDate().toLocalDate() + 
                                 " - " + consultation.getDiagnosis() + 
                                 " (Paciente: " + consultation.getPatient().getFirstName() + " " + 
                                 consultation.getPatient().getLastName() + ")");
            }
        }
        System.out.println();
        
        System.out.println("5. Medicamentos del paciente Juan Pérez:");
        List<Patient> allPatients = medicalService.findAllPatients();
        Patient juanPerez = allPatients.stream()
            .filter(p -> p.getFirstName().equals("Juan"))
            .findFirst()
            .orElse(null);
        
        if (juanPerez != null) {
            List<Medication> patientMedications = medicalService.findMedicationsByPatient(juanPerez.getId());
            for (Medication medication : patientMedications) {
                System.out.println("   - " + medication.getName() + " (" + medication.getDosage() + ")");
            }
        }
        System.out.println();
        
        System.out.println("6. Consultas con diagnóstico y nombre del paciente:");
        List<Object[]> consultationsWithNames = medicalService.findConsultationsWithPatientNames();
        for (Object[] result : consultationsWithNames) {
            String diagnosis = (String) result[0];
            String firstName = (String) result[1];
            String lastName = (String) result[2];
            LocalDateTime consultationDate = (LocalDateTime) result[3];
            System.out.println("   - " + consultationDate.toLocalDate() + " - " + diagnosis + 
                             " (Paciente: " + firstName + " " + lastName + ")");
        }
        System.out.println();
        
        System.out.println("7. Promedio de edad de los pacientes:");
        Double averageAge = medicalService.calculateAveragePatientAge();
        System.out.println("   Promedio de edad: " + String.format("%.1f", averageAge) + " años");
        System.out.println();
        
        System.out.println("8. Pacientes con obra social 'OSDE':");
        List<Patient> patientsWithOSDE = medicalService.findPatientsByObraSocial("OSDE");
        for (Patient patient : patientsWithOSDE) {
            System.out.println("   - " + patient.getFirstName() + " " + patient.getLastName() + 
                             " (Obra Social: " + patient.getObraSocial() + ")");
        }
        System.out.println();
        
        System.out.println("9. Médicos y cantidad de consultas:");
        List<Object[]> doctorsWithCount = medicalService.findDoctorsWithConsultationCount();
        for (Object[] result : doctorsWithCount) {
            String firstName = (String) result[0];
            String lastName = (String) result[1];
            String specialty = (String) result[2];
            Long consultationCount = (Long) result[3];
            System.out.println("   - " + firstName + " " + lastName + " (" + specialty + 
                             ") - Consultas: " + consultationCount);
        }
        System.out.println();
        
        System.out.println("10. Pacientes con descripción de historia clínica:");
        List<Object[]> patientsWithRecords = medicalService.findPatientsWithMedicalRecordDescription();
        for (Object[] result : patientsWithRecords) {
            String firstName = (String) result[0];
            String lastName = (String) result[1];
            String email = (String) result[2];
            String description = (String) result[3];
            System.out.println("   - " + firstName + " " + lastName + " (" + email + ")");
            if (description != null) {
                System.out.println("     Historia: " + description);
            } else {
                System.out.println("     Sin historia clínica registrada");
            }
        }
        System.out.println();
        
        System.out.println("Todas las consultas ejecutadas correctamente");
    }
}