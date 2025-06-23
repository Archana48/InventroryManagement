package com.organicsattva.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.organicsattva.entity.Customer;
import com.organicsattva.exception.CustomerNotFoundException;
import com.organicsattva.repository.CustomerRepository;

@RestController
@RequestMapping("/api/v1/auth")
//@CrossOrigin("http://122.201.127.81:3000")
@CrossOrigin("http://localhost:3000")
public class CustomerController {

    @Autowired
    private CustomerRepository customerRepository;

    @PostMapping("/customer")//post https://localhost:8080/customer
    Customer newUser(@RequestBody Customer newUser) {
        return customerRepository.save(newUser);
    }

    @GetMapping("/customers")
    List<Customer> getAllUsers() {
        return customerRepository.findAll();
    }

    @GetMapping("/customer/{id}")
    Customer getUserById(@PathVariable Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    @PutMapping("/customer/{id}")
    Customer updateUser(@RequestBody Customer newUser, @PathVariable Long id) {
        return customerRepository.findById(id)
                .map(user -> {
                    user.setCustomerName(newUser.getCustomerName());
                    user.setEmail(newUser.getEmail());
                    user.setPhoneno(newUser.getPhoneno());
                    user.setAddress(newUser.getAddress());
                    user.setCountry(newUser.getCountry());
                    user.setState(newUser.getState());
                    user.setStatecode(newUser.getStatecode());
                    user.setCity(newUser.getCity());
                    user.setPincode(newUser.getPincode());
                    user.setSalesPerson(newUser.getSalesPerson());
                    user.setCustomerGST(newUser.getCustomerGST());
                    return customerRepository.save(user);
                }).orElseThrow(() -> new CustomerNotFoundException(id));
    }

    @DeleteMapping("/customer/{id}")
    String deleteUser(@PathVariable Long id){
        if(!customerRepository.existsById(id)){
            throw new CustomerNotFoundException(id);
        }
        customerRepository.deleteById(id);
        return  "User with id "+id+" has been deleted success.";
    }



}