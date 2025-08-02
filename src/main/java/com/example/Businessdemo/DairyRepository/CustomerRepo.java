package com.example.Businessdemo.DairyRepository;

import com.example.Businessdemo.DairyModel.CustomerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface CustomerRepo extends JpaRepository<CustomerModel, Long> {

}
