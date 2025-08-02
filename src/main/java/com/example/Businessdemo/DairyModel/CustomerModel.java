package com.example.Businessdemo.DairyModel;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jdk.jfr.DataAmount;

import java.time.LocalDate;


@Entity



public class CustomerModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;
    private String customerName;
    private String customerMobileNo;
    private String customerAddress;
    private String customerLocation;
    private LocalDate date;
    private Double milkDemand;
    private Double todaysOutstanding;
    private Double overallOutstanding;

    public CustomerModel(){}

    public CustomerModel(Long customerId, String customerName,
                         String customerMobileNo, String customerAddress,
                         String customerLocation, LocalDate date, double milkDemand,
                         double todaysOutstanding, double overallOutstanding) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerMobileNo = customerMobileNo;
        this.customerAddress = customerAddress;
        this.customerLocation = customerLocation;
        this.date = date;
        this.milkDemand = milkDemand;
        this.todaysOutstanding = todaysOutstanding;
        this.overallOutstanding = overallOutstanding;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerMobileNo() {
        return customerMobileNo;
    }

    public void setCustomerMobileNo(String customerMobileNo) {
        this.customerMobileNo = customerMobileNo;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public String getCustomerLocation() {
        return customerLocation;
    }

    public void setCustomerLocation(String customerLocation) {
        this.customerLocation = customerLocation;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Double getMilkDemand() {
        return milkDemand;
    }

    public void setMilkDemand(double milkDemand) {
        this.milkDemand = milkDemand;
    }

    public Double getTodaysOutstanding() {
        return todaysOutstanding;
    }

    public void setTodaysOutstanding(Double todaysOutstanding) {
        this.todaysOutstanding = todaysOutstanding;
    }

    public Double getOverallOutstanding() {
        return overallOutstanding;
    }

    public void setOverallOutstading(Double overallOutstanding) {
        this.overallOutstanding = overallOutstanding;
    }


    @Override
    public String toString() {
        return "CustomerModel{" +
                "customerId=" + customerId +
                ", customerName='" + customerName + '\'' +
                ", customerMobileNo='" + customerMobileNo + '\'' +
                ", customerAddress='" + customerAddress + '\'' +
                ", customerLocation='" + customerLocation + '\'' +
                ", date='" + date + '\'' +
                ", milkDemand=" + milkDemand +
                ", todaysOutstanding=" + todaysOutstanding +
                ", overallOutstanding=" + overallOutstanding +
                '}';
    }
}
