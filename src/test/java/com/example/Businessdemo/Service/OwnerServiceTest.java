package com.example.Businessdemo.Service;

import com.example.Businessdemo.DairyModel.FarmerModel;
import com.example.Businessdemo.DairyModel.OwnerModel;
import com.example.Businessdemo.DairyRepository.FarmerRepo;
import com.example.Businessdemo.DairyRepository.OwnerRepo;
import com.example.Businessdemo.DairyService.FarmerService;
import com.example.Businessdemo.DairyService.OwnerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

public class OwnerServiceTest {


    @InjectMocks
    private OwnerService ownerService;

    @Mock
    private OwnerRepo ownerRepo;

    private OwnerModel owner;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

       owner = new OwnerModel();
        owner.setOwnerId(1L);
        owner.setOwnerName("Sakshi");
        owner.setOwnerMobile("9876543210");
        owner.setOwnerAddress("Pune");
        owner.setDate(LocalDate.now());
        owner.setMilkCapacity(5.0);
        owner.setTotalProfit(100.0);

    }
    @Test
    void testAddOwner_InvalidName() {
        OwnerModel owner = new OwnerModel();
        owner.setOwnerName(""); // or null

        OwnerModel result = ownerService.saveOwner(owner);

        assertEquals("Owner name must not be empty or null.", result);
    }


    @Test
    void testSaveOwner_Success() {
        when(ownerRepo.save(owner)).thenReturn(owner);

       OwnerModel saved = ownerService.saveOwner(owner);
        assertNotNull(saved);
        assertEquals("Sakshi", saved.getOwnerName());
    }

    @Test
    void testSaveOwner_InvalidName() {
        owner.setOwnerName(""); // Or null
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> ownerService.saveOwner(owner));
        assertEquals("Owner name is required.", exception.getMessage());
    }

    @Test
    void testGetOwnerById_Found() {
        when(ownerRepo.findById(1L)).thenReturn(Optional.of(owner));

        OwnerModel found = ownerService.getOwnerById(1L);
        assertNotNull(found);
        assertEquals(1, found.getOwnerId());
    }

    @Test
    void testGetOwnerById_NotFound() {
        when(ownerRepo.findById(999L)).thenReturn(Optional.empty());

        OwnerModel found = ownerService.getOwnerById(999L);
        assertNull(found);
    }

    @Test
    void testDeleteOwner_Success() {
        when(ownerRepo.findById(1L)).thenReturn(Optional.of(owner));
        doNothing().when(ownerRepo).deleteById(1L);

        String result = ownerService.deleteOwner(1L);
        assertEquals("Owner deleted successfully.", result);
    }

    @Test
    void testDeleteOwner_NotFound() {
        when(ownerRepo.findById(99L)).thenReturn(Optional.empty());

        String result = ownerService.deleteOwner(99L);
        assertEquals("Owner not found.", result);
    }

    @Test
    void testUpdateOwner_Success() {
        OwnerModel existingOwner = new OwnerModel();
        existingOwner.setOwnerId(1L);
        existingOwner.setOwnerName("Old Name");

        OwnerModel updatedOwner = new OwnerModel();
        updatedOwner.setOwnerId(1L);
        updatedOwner.setOwnerName("Test");
        updatedOwner.setOwnerMobile("9123456789");
        updatedOwner.setOwnerAddress("City");
        updatedOwner.setDate(LocalDate.now());
        updatedOwner.setMilkCapacity(1.0);
        updatedOwner.setTotalProfit(650.0);

        when(ownerRepo.findById(1L)).thenReturn(Optional.of(existingOwner)); // ✅ mock this!
        when(ownerRepo.save(any(OwnerModel.class))).thenReturn(updatedOwner); // ✅ save returns updated

        OwnerModel result = ownerService.updateOwner(1L, updatedOwner);

        assertNotNull(result);
        assertEquals("Test", result.getOwnerName());
    }


    @Test
    void testUpdateOwner_NotFound() {
        when(ownerRepo.existsById(1L)).thenReturn(false);

        OwnerModel updatedOwner = new OwnerModel();
        updatedOwner.setOwnerName("Test");
        updatedOwner.setOwnerMobile("9123456789");
        updatedOwner.setOwnerAddress("City");
        updatedOwner.setDate(LocalDate.now());
        updatedOwner.setMilkCapacity(1.0);
        updatedOwner.setTotalProfit(650.0);

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> ownerService.updateOwner(1L, updatedOwner));

        assertEquals("Owner not found.", exception.getMessage());
    }

    @Test
    void testUpdateowner_InvalidData() {
        when(ownerRepo.findById(1L)).thenReturn(Optional.of(owner));

        OwnerModel invalidOwner = new OwnerModel();
        invalidOwner.setOwnerName("Test"); // invalid name

        OwnerModel result = ownerService.updateOwner(1L, invalidOwner);
        assertEquals("Owner name must not be empty or null.", result);
    }
}


