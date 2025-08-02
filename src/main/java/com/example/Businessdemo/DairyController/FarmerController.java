package com.example.Businessdemo.DairyController;

import com.example.Businessdemo.DairyModel.CustomerModel;
import com.example.Businessdemo.DairyModel.FarmerModel;
import com.example.Businessdemo.DairyService.FarmerS;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/farmers")
@CrossOrigin(origins = "*")
public class FarmerController {

    @Autowired
    private FarmerS farmers;

    @GetMapping
    public List<FarmerModel> getAllFarmers() {
        return farmers.getAllFarmers();
    }

    @GetMapping("/{id}")
    public FarmerModel getFarmerById(@PathVariable("id") Long farmerId) {
        return farmers.getFarmerById(farmerId);
    }
    @PostMapping("/add")
    public FarmerModel addFarmer(@RequestBody FarmerModel farmer) {
        return farmers.saveFarmer(farmer);
    }



    @PutMapping("/{id}")
    public FarmerModel updateFarmer(@PathVariable("id") Long farmerId, @RequestBody FarmerModel farmer) {
        return farmers.updateFarmer(farmerId, farmer);
    }

    @DeleteMapping("/{id}")
    public String deleteFarmer(@PathVariable("id") Long farmerId) {
         farmers.deleteFarmer(farmerId);
         return "Farmer deleted Succeessfully.";
    }
}
