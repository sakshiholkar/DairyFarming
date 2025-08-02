package com.example.Businessdemo.DairyRepository;

import com.example.Businessdemo.DairyModel.OwnerModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnerRepo extends JpaRepository<OwnerModel, Long> {
}
