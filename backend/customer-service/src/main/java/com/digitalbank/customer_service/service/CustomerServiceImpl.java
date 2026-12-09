package com.digitalbank.customer_service.service;

import com.digitalbank.customer_service.entity.Customer;
import com.digitalbank.customer_service.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id).orElse(null);
    }

    @Override
public Customer updateCustomer(Long id, Customer customer) {

    Customer existingCustomer =
            customerRepository.findById(id).orElse(null);

    if(existingCustomer != null){

        existingCustomer.setCustomerNumber(customer.getCustomerNumber());
        existingCustomer.setFirstName(customer.getFirstName());
        existingCustomer.setLastName(customer.getLastName());
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setPhone(customer.getPhone());
        existingCustomer.setAccountType(customer.getAccountType());
        existingCustomer.setAccountBalance(customer.getAccountBalance());
        existingCustomer.setStatus(customer.getStatus());

        return customerRepository.save(existingCustomer);
    }

    return null;
}
}