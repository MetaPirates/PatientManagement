package com.example.PatientService.Models;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name="bills")
public class Bills {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
    private String name;
    private int age;
    private String email;
    private Date registered_date;
    private String gender;
    private String medication;
    private String address;
    private Date billgendate;
    private int patientId;
    private double cost;




    public int getPatientId() {
        return patientId;
    }



    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public Date getBillgendate() {
        return billgendate;
    }

    public void setBillgendate(Date billgendate) {
        this.billgendate = billgendate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getRegistered_date() {
        return registered_date;
    }

    public void setRegistered_date(Date registered_date) {
        this.registered_date = registered_date;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMedication() {
        return medication;
    }

    public void setMedication(String medication) {
        this.medication = medication;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }




}
