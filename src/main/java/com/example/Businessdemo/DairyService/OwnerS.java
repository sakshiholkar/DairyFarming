package com.example.Businessdemo.DairyService;


import com.example.Businessdemo.DairyModel.CustomerModel;
import com.example.Businessdemo.DairyModel.FarmerModel;
import com.example.Businessdemo.DairyModel.OwnerModel;

import java.util.List;

public interface OwnerS {

    List<OwnerModel> getAllOwners();
    OwnerModel getOwnerById(Long ownerId);
    OwnerModel saveOwner(OwnerModel owner);

    String deleteOwner(Long id);

    OwnerModel updateOwner(long ownerId, OwnerModel updatedOwner);
}

