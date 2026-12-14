package com.airtribe.meditrack.entity;

import java.time.LocalDateTime;

/**
 * Appointement
 */
public class Appointement extends MedicalEntity implements Cloneable{

    private Patient patient;
    private Doctor doctor;
    private AppointmentStatus status;
    private String reason;
    private LocalDateTime appointmentDate;
    public Appointement(String id, Patient patient, Doctor doctor, AppointmentStatus status, String reason,
            LocalDateTime appointmentDate) {
        super(id);
        this.patient = patient;
        this.doctor = doctor;
        this.status = status;
        this.reason = reason;
        this.appointmentDate = appointmentDate;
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
    public AppointmentStatus getStatus() {
        return status;
    }
    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }
    public String getReason() {
        return reason;
    }
    public void setReason(String reason) {
        this.reason = reason;
    }
    public LocalDateTime getAppointmentDate() {
        return appointmentDate;
    }
    public void setAppointmentDate(LocalDateTime appointmentDate) {
        this.appointmentDate = appointmentDate;
    }
  
   
    
    
}