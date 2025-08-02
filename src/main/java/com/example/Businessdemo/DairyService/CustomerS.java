package com.example.Businessdemo.DairyService;

import com.example.Businessdemo.DairyModel.CustomerModel;
import com.example.Businessdemo.DairyModel.FarmerModel;

import java.util.List;

public interface CustomerS {
    CustomerModel saveCustomer(CustomerModel customer);
    CustomerModel getCustomerById(long customerId);
    String deleteCustomer(Long id);
    CustomerModel updateCustomer(long customerId, CustomerModel updatedCustomer);

    List<CustomerModel> getAllCustomers(); // ✅ ADD THIS


}
