package com.example.demo.models;

import java.time.LocalDate;
import java.util.Date;

public class card {
    private String id ;
    private String fingerprint ;
    private LocalDate expiryDate;

    public card (String id , String fingerprint , LocalDate expiryDate){
        this.id = id;
        this.fingerprint= fingerprint;
        this.expiryDate=expiryDate;
    }

    public String getId() {
        return id;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public String getFingerprint() {
        return fingerprint;
    }

    @Override
    public String toString() {
        return "card{" +
                "id='" + id + '\'' +
                ", fingerprint='" + fingerprint + '\'' +
                ", expiryDate=" + expiryDate +
                '}';
    }
}
