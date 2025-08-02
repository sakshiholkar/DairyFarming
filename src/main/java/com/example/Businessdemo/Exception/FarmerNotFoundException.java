package com.example.Businessdemo.Exception;

public class FarmerNotFoundException extends RuntimeException{
    public FarmerNotFoundException(String message)
    {

        super(message);
    }
}
