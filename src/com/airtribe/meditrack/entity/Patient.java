package com.airtribe.meditrack.entity;

import java.util.ArrayList;
import java.util.List;

/**
 * Patient
 */
public class Patient extends Person implements Cloneable {

     private List<String> medicalHistory;

     public Patient(String id, String name, int age, long contactNumber, String gender) {
          super(id, name, age, contactNumber, gender);
          this.medicalHistory = new ArrayList<>();
     }
      
     public Patient(String id, String name, int age, long contactNumber, String gender, List<String>medicalHistory){
          
          super(id,name,age,contactNumber,gender);
          this.medicalHistory = medicalHistory != null ?  new ArrayList<>(medicalHistory)
                                                       : new ArrayList<>();
     }

     public List<String> getMedicalHistory() {
          return medicalHistory;
     }

     public void setMedicalHistory(List<String> medicalHistory) {
          this.medicalHistory = medicalHistory;
     }




     

    }