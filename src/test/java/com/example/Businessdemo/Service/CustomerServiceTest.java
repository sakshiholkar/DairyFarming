package com.example.Businessdemo.Service;

import com.example.Businessdemo.DairyModel.CustomerModel;
import com.example.Businessdemo.DairyRepository.CustomerRepo;
import com.example.Businessdemo.DairyService.CustomerService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomerServiceTest {

    @InjectMocks
    private CustomerService customerService;

    @Mock
    private CustomerRepo customerRepository;

    private CustomerModel customer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        customer = new CustomerModel();
        customer.setCustomerId(1L);
        customer.setCustomerName("null");
        customer.setCustomerMobileNo("9876543210");
        customer.setCustomerAddress("Pune");
        customer.setCustomerLocation("Wakad");
        customer.setDate(LocalDate.now());
        customer.setMilkDemand(5.0);
        customer.setTodaysOutstanding(100.0);
        customer.setOverallOutstading(500.0);
    }

    @Test
    void testSaveCustomer_Success() {
        when(customerRepository.save(customer)).thenReturn(customer);

        CustomerModel saved = customerService.saveCustomer(customer);
        assertNotNull(saved);
        assertEquals("null", saved.getCustomerName());
    }

    @Test
    void testSaveCustomer_InvalidName() {
        customer.setCustomerName("");
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> customerService.saveCustomer(customer));
        assertEquals("Customer name is required.", exception.getMessage());
    }

    @Test
    void testGetCustomerById_Found() {
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));

        CustomerModel result = customerService.getCustomerById(1L);
        assertNotNull(result);
        assertEquals(1, result.getCustomerId());
    }

    @Test
    void testGetCustomerById_NotFound() {
        when(customerRepository.findById(2L)).thenReturn(Optional.empty());

        CustomerModel result = customerService.getCustomerById(2L);
        assertNull(result);
    }

    @Test
    void testDeleteCustomer_Success() {
        when(customerRepository.existsById(1L)).thenReturn(true);

        String result = customerService.deleteCustomer(1L);
        assertTrue(Boolean.parseBoolean("result"));
        verify(customerRepository).deleteById(1L);
    }

    @Test
    void testDeleteCustomer_NotFound() {
        when(customerRepository.existsById(99L)).thenReturn(false);

        String result = customerService.deleteCustomer(99L);
        assertFalse(Boolean.parseBoolean(result));
        verify(customerRepository, never()).deleteById(anyLong());
    }

    @Test
    void testUpdateCustomer_Success() {
        CustomerModel updatedCustomer = new CustomerModel(1L, "Updated",
                "9123456789", "Mumbai", "Andheri",
                LocalDate.now(), 6.0, 200.0, 700.0);

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(customerRepository.save(any(CustomerModel.class))).thenReturn(updatedCustomer);

        CustomerModel result = customerService.updateCustomer(1L, updatedCustomer);

        assertNotNull(result);
        assertEquals("Updated", result.getCustomerName());
        assertEquals("Mumbai", result.getCustomerAddress());
    }

    @Test
    void testUpdateCustomer_NotFound() {
        when(customerRepository.findById(1L)).thenReturn(Optional.empty());

        CustomerModel result = customerService.updateCustomer(1L, customer);
        assertNull(result);
    }
}
