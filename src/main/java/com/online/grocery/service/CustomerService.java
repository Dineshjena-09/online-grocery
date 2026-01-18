package com.online.grocery.service;

import com.online.grocery.entity.Customer;
import com.online.grocery.exception.ResourceNotFoundException;
import com.online.grocery.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    // Constructor Injection (BEST PRACTICE)
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // CREATE
    public Customer create(Customer customer) {
        return customerRepository.save(customer);
    }

    // READ by ID
    public Customer getById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found with id: " + id));
    }

    // READ all
    public List<Customer> getAll() {
        return customerRepository.findAll();
    }

    // UPDATE
    public Customer update(Long id, Customer updatedCustomer) {
        Customer existing = getById(id);
        existing.setName(updatedCustomer.getName());
        existing.setEmail(updatedCustomer.getEmail());
        existing.setAddress(updatedCustomer.getAddress());
        existing.setPhone(updatedCustomer.getPhone());
        return customerRepository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        customerRepository.deleteById(id);
    }
}
