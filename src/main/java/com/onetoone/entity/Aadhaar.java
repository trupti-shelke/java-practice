package com.onetoone.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Aadhaar {

    @Id
    private int aid;

    private String number;

    public Aadhaar() {
    }

    public Aadhaar(int aid, String number) {
        this.aid = aid;
        this.number = number;
    }

    public int getAid() {
        return aid;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}