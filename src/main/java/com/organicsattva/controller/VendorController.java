package com.organicsattva.controller;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.organicsattva.entity.Vendor;
import com.organicsattva.exception.EmailAlreadyExistsException;
import com.organicsattva.exception.VendorNotFoundException;
import com.organicsattva.repository.VendorRepository;


@RestController
@RequestMapping("/api/v1/auth")
//@CrossOrigin("http://122.201.127.81:3000")
@CrossOrigin("http://localhost:3000")
public class VendorController {

    @Autowired
    private VendorRepository vendorRepository;
    
 
    
    
    private String lastPrefix = ""; 
    private Long lastGeneratedId = 0L; 

    @PostMapping("/vendor")
    Vendor newVendor(@RequestBody Vendor newUser) {
        Vendor vendor = new Vendor();

        String prefix = newUser.getPrefix(); // Get the prefix from the Vendor object

        if (prefix != null && !prefix.equals(lastPrefix)) {
            lastPrefix = prefix;
            lastGeneratedId = 0L;
        }

        while (true) {
            lastGeneratedId++;
            String vendorId = prefix + String.format("%03d", lastGeneratedId);
            if (!vendorRepository.existsByVendorId(vendorId)) {
                vendor.setPrefix(prefix);
                vendor.setVendorId(vendorId);

                Vendor existingVendor = vendorRepository.findByEmail(newUser.getEmail());
                if (existingVendor != null) {
                    throw new EmailAlreadyExistsException("Email already exists: " + newUser.getEmail());
                }
                vendor.setVendorName(newUser.getVendorName());
              //  vendor.setProductName(newUser.getProductName());
                vendor.setEmail(newUser.getEmail());
                vendor.setPhoneno(newUser.getPhoneno());
                vendor.setAddress(newUser.getAddress());
                vendor.setCountry(newUser.getCountry());
                vendor.setState(newUser.getState());
                vendor.setCity(newUser.getCity());
                vendor.setPincode(newUser.getPincode());
                vendor.setStatecode(newUser.getStatecode());
                vendor.setContactPerson(newUser.getContactPerson());
                vendor.setGstNo(newUser.getGstNo());
                vendor.setTanNo(newUser.getTanNo());
                vendor.setAccountNo(newUser.getAccountNo());
                vendor.setAccountName(newUser.getAccountName());
                vendor.setBranchName(newUser.getBranchName());
                vendor.setIfscCode(newUser.getIfscCode());
                vendorRepository.save(vendor);
                
                return vendor; // Return the saved vendor
            }
        }
    }

    @GetMapping("/check-email")
    public ResponseEntity<?> checkEmailExistence(@RequestParam String email) {
        Vendor existingVendor = vendorRepository.findByEmail(email);
        boolean emailExists = existingVendor != null;
        return ResponseEntity.ok().body(Map.of("exists", emailExists));
    }

    
    
    
    @GetMapping("/vendors")
    List<Vendor> getAllVendors() {
        return vendorRepository.findAll();
    }

    @GetMapping("/vendor/{id}")
    Vendor getVendorById(@PathVariable Long id) {
        return vendorRepository.findById(id)
                .orElseThrow(() -> new VendorNotFoundException(id));
    }
   

    @PutMapping("/vendor/{id}")
    Vendor updateVendor(@RequestBody Vendor newUser, @PathVariable Long id) {
        return vendorRepository.findById(id)
                .map(user -> {
                	user.setVendorId(newUser.getVendorId());
                    user.setVendorName(newUser.getVendorName());
                   // user.setProductName(newUser.getProductName());
                    user.setEmail(newUser.getEmail());
                    user.setPhoneno(newUser.getPhoneno());
                    user.setAddress(newUser.getAddress());
                    user.setCountry(newUser.getCountry());
                    user.setState(newUser.getState());
                    user.setCity(newUser.getCity());
                    user.setPincode(newUser.getPincode());
                    user.setStatecode(newUser.getStatecode());
                    user.setContactPerson(newUser.getContactPerson());
                    user.setGstNo(newUser.getGstNo());
                    user.setTanNo(newUser.getTanNo());
                    user.setAccountNo(newUser.getAccountNo());
                    user.setAccountName(newUser.getAccountName());
                    user.setBranchName(newUser.getBranchName());
                    user.setIfscCode(newUser.getIfscCode());
                   
                    return vendorRepository.save(user);
                }).orElseThrow(() -> new VendorNotFoundException(id));
    }

    @GetMapping("/existing-prefixes")
    public ResponseEntity<List<String>> getExistingPrefixes() {
        List<String> existingPrefixes = vendorRepository.findAllPrefixes();
        return ResponseEntity.ok(existingPrefixes);
    }

    @DeleteMapping("/vendor/{id}")
    String deleteVendor(@PathVariable Long id){
        if(!vendorRepository.existsById(id)){
            throw new VendorNotFoundException(id);
        }
        vendorRepository.deleteById(id);
        return  "User with id "+id+" has been deleted success.";
    }
    @GetMapping("/total-vendors")
    public Long getTotalVendors() {
        return vendorRepository.count();
    }



}