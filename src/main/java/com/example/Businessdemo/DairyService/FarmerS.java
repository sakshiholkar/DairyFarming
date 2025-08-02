package com.example.Businessdemo.DairyService;

import com.example.Businessdemo.DairyModel.CustomerModel;
import com.example.Businessdemo.DairyModel.FarmerModel;

import java.util.List;

public interface FarmerS {


    FarmerModel saveFarmer(FarmerModel farmer);

    FarmerModel getFarmerById(Long farmerId);



    FarmerModel updateFarmer(Long farmerId, FarmerModel farmer);

    String deleteFarmer(Long id);

    List<FarmerModel> getAllFarmers();







}
