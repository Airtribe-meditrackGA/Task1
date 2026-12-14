package com.airtribe.meditrack.entity;

/**
 * Bill
 */
public class Bill extends MedicalEntity {

    private final int  appointmentmentId;
    private final double baseAmount;
    private final double taxAmount;
    private final double totalAmount;
    public Bill(String id, int appointmentmentId, double baseAmount, double taxAmount, double totalAmount) {
        super(id);
        this.appointmentmentId = appointmentmentId;
        this.baseAmount = baseAmount;
        this.taxAmount = taxAmount;
        this.totalAmount = totalAmount;
    }
    public int getAppointmentmentId() {
        return appointmentmentId;
    }
    public double getBaseAmount() {
        return baseAmount;
    }
    public double getTaxAmount() {
        return taxAmount;
    }
    public double getTotalAmount() {
        return totalAmount;
    }

    


    

}