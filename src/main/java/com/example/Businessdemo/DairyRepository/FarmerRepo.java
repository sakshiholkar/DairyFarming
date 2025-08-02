package com.example.Businessdemo.DairyRepository;

import com.example.Businessdemo.DairyModel.FarmerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FarmerRepo extends JpaRepository<FarmerModel, Long> {

}
