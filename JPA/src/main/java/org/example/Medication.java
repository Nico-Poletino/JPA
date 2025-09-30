package org.example;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "medications")
public class Medication extends BaseEntity {
    
    @Column(name = "name", nullable = false, length = 200)
    private String name;
    
    @Column(name = "description", length = 1000)
    private String description;
    
    @Column(name = "dosage", length = 100)
    private String dosage;
    
    @Column(name = "manufacturer", length = 200)
    private String manufacturer;
    
    @Column(name = "price")
    private BigDecimal price;
    
    @Column(name = "requires_prescription", nullable = false)
    private Boolean requiresPrescription = false;
    
    @Column(name = "side_effects", length = 1000)
    private String sideEffects;
    
    @Column(name = "contraindications", length = 1000)
    private String contraindications;
    
    @Column(name = "active_ingredient", length = 200)
    private String activeIngredient;
    
    @ManyToMany(mappedBy = "medications", fetch = FetchType.LAZY)
    private List<Patient> patients = new ArrayList<>();
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medical_record_id")
    private MedicalRecord medicalRecord;
    
    public Medication() {
    }
    
    public Medication(String name, String description, String dosage, String manufacturer, 
                     BigDecimal price, Boolean requiresPrescription, String sideEffects, 
                     String contraindications, String activeIngredient) {
        this.name = name;
        this.description = description;
        this.dosage = dosage;
        this.manufacturer = manufacturer;
        this.price = price;
        this.requiresPrescription = requiresPrescription;
        this.sideEffects = sideEffects;
        this.contraindications = contraindications;
        this.activeIngredient = activeIngredient;
    }
    
    public void addPatient(Patient patient) {
        patients.add(patient);
        patient.getMedications().add(this);
    }
    
    public void removePatient(Patient patient) {
        patients.remove(patient);
        patient.getMedications().remove(this);
    }
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getDosage() {
        return dosage;
    }
    
    public void setDosage(String dosage) {
        this.dosage = dosage;
    }
    
    public String getManufacturer() {
        return manufacturer;
    }
    
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }
    
    public BigDecimal getPrice() {
        return price;
    }
    
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    
    public Boolean getRequiresPrescription() {
        return requiresPrescription;
    }
    
    public void setRequiresPrescription(Boolean requiresPrescription) {
        this.requiresPrescription = requiresPrescription;
    }
    
    public String getSideEffects() {
        return sideEffects;
    }
    
    public void setSideEffects(String sideEffects) {
        this.sideEffects = sideEffects;
    }
    
    public String getContraindications() {
        return contraindications;
    }
    
    public void setContraindications(String contraindications) {
        this.contraindications = contraindications;
    }
    
    public String getActiveIngredient() {
        return activeIngredient;
    }
    
    public void setActiveIngredient(String activeIngredient) {
        this.activeIngredient = activeIngredient;
    }
    
    public List<Patient> getPatients() {
        return patients;
    }
    
    public void setPatients(List<Patient> patients) {
        this.patients = patients;
    }
    
    public MedicalRecord getMedicalRecord() {
        return medicalRecord;
    }
    
    public void setMedicalRecord(MedicalRecord medicalRecord) {
        this.medicalRecord = medicalRecord;
    }
    
    @Override
    public String toString() {
        return "Medication{" +
                "id=" + getId() +
                ", name='" + name + '\'' +
                ", dosage='" + dosage + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", price=" + price +
                ", requiresPrescription=" + requiresPrescription +
                '}';
    }
}
