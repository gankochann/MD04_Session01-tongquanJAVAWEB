package com.data.demo;

import java.time.LocalDate;
import java.util.Date;

public class Customer {
    private int id;
    private String name;
    private String birthDate;
    private String address;
    private String url;

    public Customer() {
    }

    public Customer(int id, String name, String birthDate, String address, String url) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.address = address;
        this.url = url;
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

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
