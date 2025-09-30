package org.example;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "consultations")
public class Consultation extends BaseEntity {
    
    @Column(name = "consultation_date", nullable = false)
    private LocalDateTime consultationDate;
    
    @Column(name = "diagnosis", length = 500)
    private String diagnosis;
    
    @Column(name = "symptoms", length = 1000)
    private String symptoms;
    
    @Column(name = "treatment", length = 1000)
    private String treatment;
    
    @Column(name = "notes", length = 2000)
    private String notes;
    
    @Column(name = "consultation_fee")
    private Double consultationFee;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;
    
    public Consultation() {
    }
    
    public Consultation(LocalDateTime consultationDate, String diagnosis, String symptoms, 
                       String treatment, String notes, Double consultationFee, 
                       Patient patient, Doctor doctor) {
        this.consultationDate = consultationDate;
        this.diagnosis = diagnosis;
        this.symptoms = symptoms;
        this.treatment = treatment;
        this.notes = notes;
        this.consultationFee = consultationFee;
        this.patient = patient;
        this.doctor = doctor;
    }
    
    public LocalDateTime getConsultationDate() {
        return consultationDate;
    }
    
    public void setConsultationDate(LocalDateTime consultationDate) {
        this.consultationDate = consultationDate;
    }
    
    public String getDiagnosis() {
        return diagnosis;
    }
    
    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }
    
    public String getSymptoms() {
        return symptoms;
    }
    
    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }
    
    public String getTreatment() {
        return treatment;
    }
    
    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    public Double getConsultationFee() {
        return consultationFee;
    }
    
    public void setConsultationFee(Double consultationFee) {
        this.consultationFee = consultationFee;
    }
    
    public Patient getPatient() {
        return patient;
    }
    
    public void setPatient(Patient patient) {
        this.patient = patient;
    }
    
    public Doctor getDoctor() {
        return doctor;
    }
    
    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }
    
    @Override
    public String toString() {
        return "Consultation{" +
                "id=" + getId() +
                ", consultationDate=" + consultationDate +
                ", diagnosis='" + diagnosis + '\'' +
                ", patient=" + (patient != null ? patient.getFirstName() + " " + patient.getLastName() : "null") +
                ", doctor=" + (doctor != null ? doctor.getFirstName() + " " + doctor.getLastName() : "null") +
                '}';
    }
}
