package com.example.Businessdemo.DairyService;

import com.example.Businessdemo.DairyModel.CustomerModel;
import com.example.Businessdemo.DairyRepository.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService implements CustomerS {

    private final CustomerRepo customerRepo;

    @Autowired
    public CustomerService(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }
    @Override
    public List<CustomerModel> getAllCustomers() {
        return customerRepo.findAll();
    }

    @Override
    public CustomerModel saveCustomer(CustomerModel customer) {
        return customerRepo.save(customer);
    }

    @Override
    public CustomerModel getCustomerById(long customerId) {
        return customerRepo.findById(customerId).orElse(null);
    }

    @Override
    public String deleteCustomer(Long id) {
        Optional<CustomerModel> optionalCustomer = customerRepo.findById(id);
        if (optionalCustomer.isPresent()) {
            customerRepo.deleteById(id);
            return "Customer deleted successfully.";
        } else {
            return "Customer not found.";
        }
    }

    @Override
    public CustomerModel updateCustomer(long customerId, CustomerModel updatedCustomer) {
        CustomerModel existingCustomer = customerRepo.findById(customerId).orElse(null);
        if (existingCustomer != null) {
            existingCustomer.setCustomerName(updatedCustomer.getCustomerName());
            existingCustomer.setCustomerMobileNo(updatedCustomer.getCustomerMobileNo());
            existingCustomer.setCustomerAddress(updatedCustomer.getCustomerAddress());
            existingCustomer.setCustomerLocation(updatedCustomer.getCustomerLocation());
            existingCustomer.setDate(updatedCustomer.getDate());
            existingCustomer.setMilkDemand(updatedCustomer.getMilkDemand());
            existingCustomer.setTodaysOutstanding(updatedCustomer.getTodaysOutstanding());
            existingCustomer.setOverallOutstading(updatedCustomer.getOverallOutstanding()); // ✅ typo fixed
            return customerRepo.save(existingCustomer);
        } else {
            return null;
        }
    }
}
