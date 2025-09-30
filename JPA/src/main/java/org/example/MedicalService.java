package org.example;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

public class MedicalService {
    
    private EntityManagerFactory entityManagerFactory;
    private EntityManager entityManager;
    private EntityTransaction transaction;
    
    public MedicalService() {
        entityManagerFactory = Persistence.createEntityManagerFactory("medical-system");
        entityManager = entityManagerFactory.createEntityManager();
    }
    
    public void beginTransaction() {
        transaction = entityManager.getTransaction();
        transaction.begin();
    }
    
    public void commitTransaction() {
        if (transaction != null && transaction.isActive()) {
            transaction.commit();
        }
    }
    
    public void rollbackTransaction() {
        if (transaction != null && transaction.isActive()) {
            transaction.rollback();
        }
    }
    
    public void close() {
        if (entityManager != null) {
            entityManager.close();
        }
        if (entityManagerFactory != null) {
            entityManagerFactory.close();
        }
    }
    
    public Patient savePatient(Patient patient) {
        entityManager.persist(patient);
        return patient;
    }
    
    public Doctor saveDoctor(Doctor doctor) {
        entityManager.persist(doctor);
        return doctor;
    }
    
    public Consultation saveConsultation(Consultation consultation) {
        entityManager.persist(consultation);
        return consultation;
    }
    
    public MedicalRecord saveMedicalRecord(MedicalRecord medicalRecord) {
        entityManager.persist(medicalRecord);
        return medicalRecord;
    }
    
    public Medication saveMedication(Medication medication) {
        entityManager.persist(medication);
        return medication;
    }
    
    public List<Patient> findPatientsOlderThan30() {
        String jpql = "SELECT p FROM Patient p WHERE p.birthDate < :cutoffDate";
        LocalDate cutoffDate = LocalDate.now().minusYears(30);
        
        TypedQuery<Patient> query = entityManager.createQuery(jpql, Patient.class);
        query.setParameter("cutoffDate", cutoffDate);
        
        return query.getResultList();
    }
    
    public List<Consultation> findConsultationsByDoctor(Long doctorId) {
        String jpql = "SELECT c FROM Consultation c WHERE c.doctor.id = :doctorId ORDER BY c.consultationDate DESC";
        
        TypedQuery<Consultation> query = entityManager.createQuery(jpql, Consultation.class);
        query.setParameter("doctorId", doctorId);
        
        return query.getResultList();
    }
    
    public List<Medication> findMedicationsByPatient(Long patientId) {
        String jpql = "SELECT m FROM Medication m JOIN m.patients p WHERE p.id = :patientId";
        
        TypedQuery<Medication> query = entityManager.createQuery(jpql, Medication.class);
        query.setParameter("patientId", patientId);
        
        return query.getResultList();
    }
    
    public List<Object[]> findConsultationsWithPatientNames() {
        String jpql = "SELECT c.diagnosis, p.firstName, p.lastName, c.consultationDate " +
                     "FROM Consultation c JOIN c.patient p ORDER BY c.consultationDate DESC";
        
        TypedQuery<Object[]> query = entityManager.createQuery(jpql, Object[].class);
        return query.getResultList();
    }
    
    public Double calculateAveragePatientAge() {
        String jpql = "SELECT AVG(YEAR(CURRENT_DATE) - YEAR(p.birthDate)) FROM Patient p";
        
        TypedQuery<Double> query = entityManager.createQuery(jpql, Double.class);
        Double result = query.getSingleResult();
        return result != null ? result : 0.0;
    }
    
    public List<Patient> findPatientsByObraSocial(String obraSocial) {
        String jpql = "SELECT p FROM Patient p WHERE p.obraSocial = :obraSocial";
        
        TypedQuery<Patient> query = entityManager.createQuery(jpql, Patient.class);
        query.setParameter("obraSocial", obraSocial);
        
        return query.getResultList();
    }
    
    public List<Object[]> findDoctorsWithConsultationCount() {
        String jpql = "SELECT d.firstName, d.lastName, d.specialty, COUNT(c.id) as consultationCount " +
                     "FROM Doctor d LEFT JOIN d.consultations c " +
                     "GROUP BY d.id, d.firstName, d.lastName, d.specialty " +
                     "ORDER BY consultationCount DESC";
        
        TypedQuery<Object[]> query = entityManager.createQuery(jpql, Object[].class);
        return query.getResultList();
    }
    
    public List<Object[]> findPatientsWithMedicalRecordDescription() {
        String jpql = "SELECT p.firstName, p.lastName, p.email, mr.description " +
                     "FROM Patient p LEFT JOIN p.medicalRecord mr " +
                     "ORDER BY p.lastName, p.firstName";
        
        TypedQuery<Object[]> query = entityManager.createQuery(jpql, Object[].class);
        return query.getResultList();
    }
    
    public Patient findPatientById(Long id) {
        return entityManager.find(Patient.class, id);
    }
    
    public Doctor findDoctorById(Long id) {
        return entityManager.find(Doctor.class, id);
    }
    
    public List<Patient> findAllPatients() {
        String jpql = "SELECT p FROM Patient p ORDER BY p.lastName, p.firstName";
        TypedQuery<Patient> query = entityManager.createQuery(jpql, Patient.class);
        return query.getResultList();
    }
    
    public List<Doctor> findAllDoctors() {
        String jpql = "SELECT d FROM Doctor d ORDER BY d.lastName, d.firstName";
        TypedQuery<Doctor> query = entityManager.createQuery(jpql, Doctor.class);
        return query.getResultList();
    }
    
    public List<Consultation> findAllConsultations() {
        String jpql = "SELECT c FROM Consultation c ORDER BY c.consultationDate DESC";
        TypedQuery<Consultation> query = entityManager.createQuery(jpql, Consultation.class);
        return query.getResultList();
    }
    
    public List<Medication> findAllMedications() {
        String jpql = "SELECT m FROM Medication m ORDER BY m.name";
        TypedQuery<Medication> query = entityManager.createQuery(jpql, Medication.class);
        return query.getResultList();
    }
}
