package org.example;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "medical_records")
public class MedicalRecord extends BaseEntity {
    
    @Column(name = "description", length = 2000)
    private String description;
    
    @Column(name = "blood_type", length = 10)
    private String bloodType;
    
    @Column(name = "allergies", length = 1000)
    private String allergies;
    
    @Column(name = "chronic_conditions", length = 1000)
    private String chronicConditions;
    
    @Column(name = "emergency_contact_name", length = 100)
    private String emergencyContactName;
    
    @Column(name = "emergency_contact_phone", length = 20)
    private String emergencyContactPhone;
    
    @Column(name = "last_medical_checkup")
    private LocalDate lastMedicalCheckup;
    
    @Column(name = "height")
    private Double height;
    
    @Column(name = "weight")
    private Double weight;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
    
    @OneToMany(mappedBy = "medicalRecord", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Medication> prescribedMedications = new ArrayList<>();
    
    public MedicalRecord() {
    }
    
    public MedicalRecord(String description, String bloodType, String allergies, 
                        String chronicConditions, String emergencyContactName, 
                        String emergencyContactPhone, LocalDate lastMedicalCheckup, 
                        Double height, Double weight, Patient patient) {
        this.description = description;
        this.bloodType = bloodType;
        this.allergies = allergies;
        this.chronicConditions = chronicConditions;
        this.emergencyContactName = emergencyContactName;
        this.emergencyContactPhone = emergencyContactPhone;
        this.lastMedicalCheckup = lastMedicalCheckup;
        this.height = height;
        this.weight = weight;
        this.patient = patient;
    }
    
    public Double getBMI() {
        if (height != null && weight != null && height > 0) {
            double heightInMeters = height / 100.0;
            return weight / (heightInMeters * heightInMeters);
        }
        return null;
    }
    
    public void addPrescribedMedication(Medication medication) {
        prescribedMedications.add(medication);
        medication.setMedicalRecord(this);
    }
    
    public void removePrescribedMedication(Medication medication) {
        prescribedMedications.remove(medication);
        medication.setMedicalRecord(null);
    }
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getBloodType() {
        return bloodType;
    }
    
    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }
    
    public String getAllergies() {
        return allergies;
    }
    
    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }
    
    public String getChronicConditions() {
        return chronicConditions;
    }
    
    public void setChronicConditions(String chronicConditions) {
        this.chronicConditions = chronicConditions;
    }
    
    public String getEmergencyContactName() {
        return emergencyContactName;
    }
    
    public void setEmergencyContactName(String emergencyContactName) {
        this.emergencyContactName = emergencyContactName;
    }
    
    public String getEmergencyContactPhone() {
        return emergencyContactPhone;
    }
    
    public void setEmergencyContactPhone(String emergencyContactPhone) {
        this.emergencyContactPhone = emergencyContactPhone;
    }
    
    public LocalDate getLastMedicalCheckup() {
        return lastMedicalCheckup;
    }
    
    public void setLastMedicalCheckup(LocalDate lastMedicalCheckup) {
        this.lastMedicalCheckup = lastMedicalCheckup;
    }
    
    public Double getHeight() {
        return height;
    }
    
    public void setHeight(Double height) {
        this.height = height;
    }
    
    public Double getWeight() {
        return weight;
    }
    
    public void setWeight(Double weight) {
        this.weight = weight;
    }
    
    public Patient getPatient() {
        return patient;
    }
    
    public void setPatient(Patient patient) {
        this.patient = patient;
    }
    
    public List<Medication> getPrescribedMedications() {
        return prescribedMedications;
    }
    
    public void setPrescribedMedications(List<Medication> prescribedMedications) {
        this.prescribedMedications = prescribedMedications;
    }
    
    @Override
    public String toString() {
        return "MedicalRecord{" +
                "id=" + getId() +
                ", description='" + description + '\'' +
                ", bloodType='" + bloodType + '\'' +
                ", patient=" + (patient != null ? patient.getFirstName() + " " + patient.getLastName() : "null") +
                '}';
    }
}
