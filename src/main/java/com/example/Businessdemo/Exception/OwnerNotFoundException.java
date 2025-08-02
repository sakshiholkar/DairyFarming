package com.example.Businessdemo.Exception;

public class OwnerNotFoundException extends RuntimeException{

     OwnerNotFoundException(String message)
     {
        super(message);
    }
}
