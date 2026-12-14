package com.airtribe.meditrack.entity;

/**
 * Person
 */
public abstract class Person extends MedicalEntity{
    
    private String name;
    private int age;
    private long contactNumber;
    private String gender;

    
    public Person(String id, String name, int age, long contactNumber, String gender) {
        super(id);
        this.name = name;
        this.age = age;
        this.contactNumber = contactNumber;
        this.gender = gender;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public long getContactNumber() {
        return contactNumber;
    }
    public void setContactNumber(long contactNumber) {
        this.contactNumber = contactNumber;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
 
    

           
}