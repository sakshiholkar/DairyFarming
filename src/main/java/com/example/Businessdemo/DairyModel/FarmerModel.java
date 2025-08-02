package com.example.Businessdemo.DairyModel;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity


public class FarmerModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long farmerId;
    private String farmerName;
    private String farmerMobile;
    private String address;
    private String date;
    private double milkDispatch;
    private double totalAmount;

    public FarmerModel() {
    }

    public FarmerModel(Long farmerId, String farmerName, String farmerMobile, String address, String date, double milkDispatch, double totalAmount) {
        this.farmerId = farmerId;
        this.farmerName = farmerName;
        this.farmerMobile = farmerMobile;
        this.address = address;
        this.date = date;
        this.milkDispatch = milkDispatch;
        this.totalAmount = totalAmount;
    }

    public Long getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(Long farmerId) {
        this.farmerId = farmerId;
    }

    public String getFarmerName() {
        return farmerName;
    }

    public void setFarmerName(String farmerName) {
        this.farmerName = farmerName;
    }

    public String getFarmerMobile() {
        return farmerMobile;
    }

    public void setFarmerMobile(String farmerMobile) {
        this.farmerMobile = farmerMobile;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getMilkDispatch() {
        return milkDispatch;
    }

    public void setMilkDispatch(double milkDispatch) {
        this.milkDispatch = milkDispatch;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return "FarmerModel{" +
                "farmerId=" + farmerId +
                ", farmerName='" + farmerName + '\'' +
                ", farmerMobile='" + farmerMobile + '\'' +
                ", address='" + address + '\'' +
                ", date='" + date + '\'' +
                ", milkDispatch=" + milkDispatch +
                ", totalAmount=" + totalAmount +
                '}';
    }
}

