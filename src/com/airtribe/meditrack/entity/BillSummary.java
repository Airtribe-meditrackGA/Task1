package com.airtribe.meditrack.entity;

/**
 * BillSummary
 */
public final class BillSummary {

    private final String billId;
    private final String appointmentId;
    private final double baseAmount;
    private final double taxAmount;
    private final double otherCharges;
    private final double payableAmount;
    public BillSummary(String billId, String appointmentId, double baseAmount, double taxAmount, double otherCharges,
            double payableAmount) {
        this.billId = billId;
        this.appointmentId = appointmentId;
        this.baseAmount = baseAmount;
        this.taxAmount = taxAmount;
        this.otherCharges = otherCharges;
        this.payableAmount = payableAmount;
    }
    public String getBillId() {
        return billId;
    }
    public String getAppointmentId() {
        return appointmentId;
    }
    public double getBaseAmount() {
        return baseAmount;
    }
    public double getTaxAmount() {
        return taxAmount;
    }
    public double getOtherCharges() {
        return otherCharges;
    }
    public double getPayableAmount() {
        return payableAmount;
    }

    


    
}