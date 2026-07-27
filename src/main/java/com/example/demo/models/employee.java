package com.example.demo.models;

import java.util.Date;

public class employee {

    private long id ;
    private String firstName;
    private String lastName ;
    public enum Position {QA,BE,FE,HR};
    private Position position ;
    private Date dateOfBirth ;


    public employee (long id, String firstName , String lastName ,Position position, Date dateOfBirth){
        this.id= id ;
        this.firstName= firstName;
        this.lastName= lastName;
        this.position = position;
        this.dateOfBirth= dateOfBirth;

    }

    public long getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public Position getPosition() {
        return position;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }


    @Override
    public String toString() {
        return "employee{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", position=" + position +
                ", dateOfBirth=" + dateOfBirth +
                '}';
    }

    public double  calculationQA(){
        System.out.println("calculation for QA position ");
        return 1000;
    }
    public double  calculationBE(){
        System.out.println("calculation for BE position ");
        return 12000;
    }
    public double  calculationFE(){
        System.out.println("calculation for FE position ");
        return 2999;
    }
    public double  calculationHR(){
        System.out.println("calculation for HR position ");
        return 49900;
    }
}
