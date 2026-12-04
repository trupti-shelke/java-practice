package com.onetoone.entity;

import com.onetoone.entity.Aadhaar;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Student {

    @Id
    private int id;

    private String name;

    @OneToOne
    private Aadhaar aadhaar;

    public Student() {
    }

    public Student(int id, String name, Aadhaar aadhaar) {
        this.id = id;
        this.name = name;
        this.aadhaar = aadhaar;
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

    public Aadhaar getAadhaar() {
        return aadhaar;
    }

    public void setAadhaar(Aadhaar aadhaar) {
        this.aadhaar = aadhaar;
    }
}