package com.example.Businessdemo.DairyController;

import com.example.Businessdemo.DairyModel.CustomerModel;
import com.example.Businessdemo.DairyService.CustomerS;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerS customers;

    @GetMapping
    public List<CustomerModel> getAllCustomers() {
        return customers.getAllCustomers();
    }

    @GetMapping("/{id}")
    public CustomerModel getCustomerById(@PathVariable("id") long customerId) {
        return customers.getCustomerById(customerId);
    }

    @PostMapping("/add")
    public CustomerModel addCustomer(@RequestBody CustomerModel customer) {
        return customers.saveCustomer(customer);
    }


    @PutMapping("/{id}")
    public CustomerModel updateCustomer(@PathVariable("id") long customerId, @RequestBody CustomerModel customer) {
        return customers.updateCustomer(customerId, customer); // returns validation message or success
    }

    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable("id") long customerId) {
        customers.deleteCustomer(customerId);
        return "Customer deleted successfully.";
    }
}
