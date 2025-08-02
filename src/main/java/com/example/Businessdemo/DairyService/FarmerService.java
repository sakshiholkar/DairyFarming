package com.example.Businessdemo.DairyService;


import com.example.Businessdemo.DairyModel.CustomerModel;
import com.example.Businessdemo.DairyModel.FarmerModel;
import com.example.Businessdemo.DairyRepository.FarmerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FarmerService implements FarmerS {

    private final FarmerRepo farmerRepo;

    @Autowired
    public FarmerService(FarmerRepo farmerRepo) {
        this.farmerRepo = farmerRepo;
    }

    @Override
    public List<FarmerModel> getAllFarmers() {
        return farmerRepo.findAll();
    }


    @Override
    public FarmerModel saveFarmer(FarmerModel farmer) {
        return farmerRepo.save(farmer);
    }


    @Override
    public FarmerModel getFarmerById(Long farmerId) {
        return farmerRepo.findById(farmerId).orElse(null);
    }


    @Override
    public String deleteFarmer(Long id) {
        Optional<FarmerModel> optionalFarmer = farmerRepo.findById(id);
        if (optionalFarmer.isPresent()) {
            farmerRepo.deleteById(id);
            return "Farmer deleted successfully.";
        } else {
            return "Farmer not found.";
        }
    }


    @Override
    public FarmerModel updateFarmer(Long farmerId, FarmerModel updatedFarmer) {
        FarmerModel existingFarmer = farmerRepo.findById(farmerId).orElse(null);
        if (existingFarmer != null) {
            existingFarmer.setFarmerName(updatedFarmer.getFarmerName());
            existingFarmer.setFarmerMobile(updatedFarmer.getFarmerMobile());
            existingFarmer.setAddress(updatedFarmer.getAddress());
            existingFarmer.setDate(updatedFarmer.getDate());
            existingFarmer.setMilkDispatch(updatedFarmer.getMilkDispatch());
            existingFarmer.setTotalAmount(updatedFarmer.getTotalAmount());

            return farmerRepo.save(existingFarmer);
        } else {
            return null;
        }

    }
}

