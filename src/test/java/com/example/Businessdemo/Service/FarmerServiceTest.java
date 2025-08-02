package com.example.Businessdemo.Service;

import com.example.Businessdemo.DairyModel.CustomerModel;
import com.example.Businessdemo.DairyModel.FarmerModel;
import com.example.Businessdemo.DairyModel.FarmerModel;
import com.example.Businessdemo.DairyRepository.CustomerRepo;
import com.example.Businessdemo.DairyRepository.FarmerRepo;
import com.example.Businessdemo.DairyService.FarmerService;
import com.example.Businessdemo.DairyService.FarmerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

public class FarmerServiceTest {


        @InjectMocks
        private FarmerService farmerService;

        @Mock
        private FarmerRepo farmerRepo;

        private FarmerModel farmer;

        @BeforeEach
        void setUp() {
            MockitoAnnotations.openMocks(this);

           farmer = new FarmerModel();
            farmer.setFarmerId(1L);
            farmer.setFarmerName("Sakshi");
            farmer.setFarmerMobile("9876543210");
            farmer.setAddress("Pune");
            farmer.setDate("15-07-2025");
            farmer.setMilkDispatch(5.0);
            farmer.setTotalAmount(100.0);

        }


    @Test
    void testSaveFarmer_Success() {
        when(farmerRepo.save(farmer)).thenReturn(farmer);

        FarmerModel saved = farmerService.saveFarmer(farmer);
        assertNotNull(saved);
        assertEquals("Sakshi", saved.getFarmerName());
    }

    @Test
    void testSaveFarmer_InvalidName() {
        farmer.setFarmerName(""); // Or null
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> farmerService.saveFarmer(farmer));
        assertEquals("Farmer name is required.", exception.getMessage());
    }

    @Test
        void testGetFarmerById_Found() {
            when(farmerRepo.findById(1L)).thenReturn(Optional.of(farmer));

            FarmerModel found = farmerService.getFarmerById(1L);
            assertNotNull(found);
            assertEquals(1L, found.getFarmerId());
        }

        @Test
        void testGetFarmerById_NotFound() {
            when(farmerRepo.findById(999L)).thenReturn(Optional.empty());

            FarmerModel found = farmerService.getFarmerById(999L);
            assertNull(found);
        }

        @Test
        void testDeleteFarmer_Success() {
            when(farmerRepo.findById(1L)).thenReturn(Optional.of(farmer));
            doNothing().when(farmerRepo).deleteById(1L);

            String result = farmerService.deleteFarmer(1L);
            assertEquals("Farmer deleted successfully.", result);
        }

        @Test
        void testDeleteFarmer_NotFound() {
            when(farmerRepo.findById(99L)).thenReturn(Optional.empty());

            String result = farmerService.deleteFarmer(99L);
            assertEquals("Farmer not found.", result);
        }

    @Test
    void testUpdateFarmer_Success() {
        FarmerModel existingFarmer = new FarmerModel();
        existingFarmer.setFarmerId(1L);
        existingFarmer.setFarmerName("Old Name");

        FarmerModel updatedFarmer = new FarmerModel();
        updatedFarmer.setFarmerId(1L);
        updatedFarmer.setFarmerName("Sakshi");
        updatedFarmer.setFarmerMobile("234567809");
        updatedFarmer.setAddress("Hol");
        updatedFarmer.setDate("18-07-2025");
        updatedFarmer.setMilkDispatch(9.0);

        when(farmerRepo.findById(1L)).thenReturn(Optional.of(existingFarmer)); // ✅ mock this!
        when(farmerRepo.save(any(FarmerModel.class))).thenReturn(updatedFarmer); // ✅ save returns updated

        FarmerModel result = farmerService.updateFarmer(1L, updatedFarmer);

        assertNotNull(result);
        assertEquals("Sakshi", result.getFarmerName());
    }


    @Test
        void testUpdateFarmer_NotFound() {
            when(farmerRepo.findById(99L)).thenReturn(Optional.empty());

            FarmerModel updatedFarmer = new FarmerModel();
            updatedFarmer.setFarmerName("Test");
            updatedFarmer.setFarmerMobile("9123456789");
            updatedFarmer.setAddress("City");
            updatedFarmer.setDate("15-07-2025");
            updatedFarmer.setMilkDispatch(1.0);


            FarmerModel result = farmerService.updateFarmer(99L, updatedFarmer);
            assertEquals("Farmer not found.", result);
        }

        @Test
        void testUpdatefarmer_InvalidData() {
            when(farmerRepo.findById(1L)).thenReturn(Optional.of(farmer));

            FarmerModel invalidFarmer = new FarmerModel();
            invalidFarmer.setFarmerName("Test"); // invalid name

            FarmerModel result = farmerService.updateFarmer(1L, invalidFarmer);
            assertEquals("Farmer name must not be empty or null.", result);
        }
    }


