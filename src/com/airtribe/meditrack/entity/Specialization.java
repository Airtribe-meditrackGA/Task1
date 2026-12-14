package com.airtribe.meditrack.entity;

/**
 * Specialization
 */
public enum Specialization {

    GENERAL_PHYSICIAN("General Physician"),
    CARDIOLOGY("Cardiology"),
    NEUROLOGY("Neurology"),
    DERMATOLOGY("Dermatology"),
    GYNOCOLOGY("Gynocology");

    private final String department;

    Specialization(String department){
        this.department = department;
    }

    public String getDepartment(){
        return department;
    }

    
}