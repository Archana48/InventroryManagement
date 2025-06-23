package com.organicsattva.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
import org.springframework.web.bind.annotation.RestController;

import com.organicsattva.entity.MixingStatus;
import com.organicsattva.entity.Packaging;
import com.organicsattva.entity.PackagingStatus;
import com.organicsattva.entity.ProcessingStatus;
import com.organicsattva.exception.InsufficientStockException;
import com.organicsattva.repository.MixingStatusRepository;
import com.organicsattva.repository.PackagingRepository;
import com.organicsattva.repository.PackagingStatusRepository;
import com.organicsattva.repository.ProcessingStatusRepository;

@RestController
@RequestMapping("api/v1/auth/packaging")
@CrossOrigin("http://localhost:3000")
public class PackagingController {

    private final PackagingRepository packagingRepository;
    private final PackagingStatusRepository packagingStatusRepository;
    private final MixingStatusRepository mixingStatusRepository;
    private final ProcessingStatusRepository processingStatusRepository;

    @Autowired
    public PackagingController(PackagingRepository packagingRepository, PackagingStatusRepository packagingStatusRepository,MixingStatusRepository mixingStatusRepository,ProcessingStatusRepository processingStatusRepository) {
        this.packagingRepository = packagingRepository;
        this.packagingStatusRepository = packagingStatusRepository;
        this.mixingStatusRepository=mixingStatusRepository;
        this.processingStatusRepository=processingStatusRepository;
    }

    @GetMapping
    public List<Packaging> getAllPackaging() {
        return packagingRepository.findAll();
    }
    @GetMapping("/stockstatus")
    public List<PackagingStatus> getAllPackagingStatus() {
        return packagingStatusRepository.findAll();
    }

    @GetMapping("/{id}")
    public Packaging getPackagingById(@PathVariable Long id) {
        return packagingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Packaging not found with id: " + id));
    }

    @PostMapping("/newpacket")
    public Packaging createPackaging(@RequestBody Packaging packaging) {
        // Check if the product name exists in PackagingStatus table
//        String productName = packaging.getProductName();
        String productName = packaging.getPacketName();
        PackagingStatus existingStatus = packagingStatusRepository.findByProductName(productName);
        String productType=packaging.getProductType();
        if (existingStatus != null) {
            // Product name exists, update mixingStockWeight and packetQuantity
            existingStatus.setMixingStockWeight(existingStatus.getMixingStockWeight() + packaging.getProductWeight());
            existingStatus.setPacketQuantity(existingStatus.getPacketQuantity() + packaging.getCreatedPacketQuantity());
            existingStatus.setProductType(productType);
            setPackagingStatus(existingStatus); 
            packagingStatusRepository.save(existingStatus);
        } else {
            // Product name doesn't exist, create a new entry in PackagingStatus table
            PackagingStatus newStatus = new PackagingStatus();
            newStatus.setProductName(productName);
            newStatus.setProductType(productType);
            newStatus.setMixingStockWeight(packaging.getProductWeight());
            newStatus.setPacketQuantity(packaging.getCreatedPacketQuantity());
            setPackagingStatus(newStatus);
            packagingStatusRepository.save(newStatus);
        }

        // Save the packaging record
        return packagingRepository.save(packaging);
    }
    private void setPackagingStatus(PackagingStatus packagingStatus) {
        double packetQuantity = packagingStatus.getPacketQuantity();
        if (packetQuantity <= 50) {
            packagingStatus.setStatus("Insufficient Stock");
        } else if (packetQuantity <= 100) {
            packagingStatus.setStatus("Low Stock");
        } else {
            packagingStatus.setStatus("In Stock");
        }
    }

    @PostMapping("/subtract-mixing-stock")
    public ResponseEntity<String> subtractMixingStock(@RequestBody Map<String, Object> requestData) {
        String productName = (String) requestData.get("productName");
        String productWeightStr = (String) requestData.get("productWeight");

        try {
            double productWeight = Double.parseDouble(productWeightStr);

            MixingStatus mixingStatus = mixingStatusRepository.findByProductName(productName);
            if (mixingStatus != null) {
                double currentStockWeight = mixingStatus.getMixingStockWeight();
                
                if(currentStockWeight>=productWeight) {
                mixingStatus.setMixingStockWeight(currentStockWeight - productWeight);
                mixingStatusRepository.save(mixingStatus);
                }else {
                	throw new InsufficientStockException("Insufficient stock in MixingStatus for " + productName);
                }
                
                return ResponseEntity.ok("Mixing stock updated successfully.");
            } else {
                return ResponseEntity.badRequest().body("Product not found in MixingStatus.");
            }
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body("Invalid product weight format.");
        }
    }


    @PostMapping("/subtract-processing-stock")
    public ResponseEntity<String> subtractProcessingStock(@RequestBody Map<String, Object> requestData) {
        String productName = (String) requestData.get("productName");
        String productWeightStr = (String) requestData.get("productWeight");

        try {
            double productWeight = Double.parseDouble(productWeightStr);

            ProcessingStatus processingStatus = processingStatusRepository.findByProductName(productName);
            if (processingStatus != null) {
                double currentStockWeight = processingStatus.getProcessingStockWeight();
                
                if(currentStockWeight>=productWeight) {
                processingStatus.setProcessingStockWeight(currentStockWeight - productWeight);
                processingStatusRepository.save(processingStatus);
                }else {
                	throw new InsufficientStockException("Insufficient stock in Processing for "+ productName);
                }
                
                return ResponseEntity.ok("Processing stock updated successfully.");
            } else {
                return ResponseEntity.badRequest().body("Product not found in ProcessingStatus.");
            }
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body("Invalid product weight format.");
        }
    }

    @PutMapping("/{id}")
    public Packaging updatePackaging(@PathVariable Long id, @RequestBody Packaging updatedPackaging) {
        return packagingRepository.findById(id)
                .map(packaging -> {
                    packaging.setProductType(updatedPackaging.getProductType());
                    packaging.setProductName(updatedPackaging.getProductName());
                    packaging.setProductWeight(updatedPackaging.getProductWeight());
                    packaging.setPacketName(updatedPackaging.getPacketName());
                    packaging.setPacketWeightkg(updatedPackaging.getPacketWeightkg());
                    packaging.setPacketWeightgm(updatedPackaging.getPacketWeightgm());
                    packaging.setLaminationName(updatedPackaging.getLaminationName());
                    packaging.setCreatedPacketQuantity(updatedPackaging.getCreatedPacketQuantity());
                    return packagingRepository.save(packaging);
                })
                .orElseThrow(() -> new RuntimeException("Packaging not found with id: " + id));
    }

    @DeleteMapping("/{id}")
    public void deletePackaging(@PathVariable Long id) {
        packagingRepository.deleteById(id);
    }
    @GetMapping("/product-names")
    public List<String> getAllProductNames() {
        List<MixingStatus> mixingStatusList = mixingStatusRepository.findAll();
        return mixingStatusList.stream()
                .map(MixingStatus::getProductName)
                .collect(Collectors.toList());
    }
    
    @GetMapping("/product-names-processing")
    public List<String> getAllProcessingProductNames() {
        List<ProcessingStatus> processingStatusList = processingStatusRepository.findAll();
        return processingStatusList.stream()
                .map(ProcessingStatus::getProductName)
                .collect(Collectors.toList());
    }
    @GetMapping("/allproductnames")
    public List<String> getAllPackagingProductNames() {
        List<PackagingStatus> packagingStatusList = packagingStatusRepository.findAll();
        return packagingStatusList.stream()
                .map(PackagingStatus::getProductName)
                .collect(Collectors.toList());
    }

}
