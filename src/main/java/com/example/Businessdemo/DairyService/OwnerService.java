package com.example.Businessdemo.DairyService;

import com.example.Businessdemo.DairyModel.OwnerModel;
import com.example.Businessdemo.DairyRepository.OwnerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;



@Service
public class OwnerService implements OwnerS {

    private final OwnerRepo ownerRepo;
@Autowired
    public OwnerService(OwnerRepo ownerRepo) {

        this.ownerRepo = ownerRepo;
    }

    @Override
    public List<OwnerModel> getAllOwners() {

        return ownerRepo.findAll();

    }


    @Override
    public OwnerModel saveOwner(OwnerModel owner) {
        return ownerRepo.save(owner);
    }


    @Override
    public OwnerModel getOwnerById(Long ownerId) {
        return ownerRepo.findById(ownerId).orElse(null);
    }


    @Override
    public String deleteOwner(Long id) {
      Optional<OwnerModel> optionalOwner =ownerRepo.findById(id);
      if (optionalOwner.isPresent()){
          ownerRepo.deleteById(id);
          return "Owner deleted Successfully";
      }
      else {
          return "Owner not found";
      }
    }

    @Override
    public OwnerModel updateOwner(long ownerId, OwnerModel updatedOwner) {
        OwnerModel existingOwner = ownerRepo.findById(ownerId).orElse(null);
        if (existingOwner != null) {
            existingOwner.setOwnerName(updatedOwner.getOwnerName());
            existingOwner.setOwnerMobile(updatedOwner.getOwnerMobile());
            existingOwner.setOwnerAddress(updatedOwner.getOwnerAddress());
            existingOwner.setDate(updatedOwner.getDate());
            existingOwner.setMilkCapacity(updatedOwner.getMilkCapacity());
            existingOwner.setTotalProfit(updatedOwner.getTotalProfit());

            return ownerRepo.save(existingOwner);
        } else {
            return null;
        }
    }


}
