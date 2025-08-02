package com.example.Businessdemo.DairyController;

import com.example.Businessdemo.DairyModel.OwnerModel;
import com.example.Businessdemo.DairyService.OwnerS;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/owners")
@CrossOrigin(origins = "*")
public class OwnerController {

    @Autowired
    private OwnerS owners;

    // ✅ Get all owners
    @GetMapping
    public List<OwnerModel> getAllOwners() {
        return owners.getAllOwners();
    }

    // ✅ Get owner by ID
    @GetMapping("/{id}")
    public OwnerModel getOwnerById(@PathVariable("id") Long ownerId) {
        return owners.getOwnerById(ownerId);
    }


    @PostMapping("/add")
    public OwnerModel addOwner(@RequestBody OwnerModel owner) {
        return owners.saveOwner(owner);
    }


    // ✅ Update owner by ID with validation message
    @PutMapping("/{id}")
    public OwnerModel updateOwner(@PathVariable("id") Long ownerId, @RequestBody OwnerModel owner) {
        return owners.updateOwner(ownerId, owner);
    }

    // ✅ Delete owner by ID with confirmation
    @DeleteMapping("/{id}")
    public String deleteOwner(@PathVariable("id") Long ownerId) {
        owners.deleteOwner(ownerId);
        return "Owner deleted successfully";
    }
}
