package com.airtribe.meditrack.entity;

/**
 * Doctor
 */
public class Doctor extends Person {

    private Specialization specialization;
    private boolean availability;
    private double consultationFee;
    public Doctor(String id, String name, int age, long contactNumber, String gender, Specialization specialization,
            boolean availability, double consultationFee) {
        super(id, name, age, contactNumber, gender);
        this.specialization = specialization;
        this.availability = availability;
        this.consultationFee = consultationFee;
    }
    public Specialization getSpecialization() {
        return specialization;
    }
    public void setSpecialization(Specialization specialization) {
        this.specialization = specialization;
    }
    public boolean isAvailability() {
        return availability;
    }
    public void setAvailability(boolean availability) {
        this.availability = availability;
    }
    public double getConsultationFee() {
        return consultationFee;
    }
    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    


    
}