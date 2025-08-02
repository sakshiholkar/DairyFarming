package com.example.Businessdemo.Exception;

public class CustomerNotFoundException  extends RuntimeException
{
    CustomerNotFoundException(String message)
    {
        super(message);
    }
}
