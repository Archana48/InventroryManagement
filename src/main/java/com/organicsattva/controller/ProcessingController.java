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

import com.organicsattva.entity.Processing;
import com.organicsattva.entity.ProcessingStatus;
import com.organicsattva.entity.ProductStatus;
import com.organicsattva.exception.InsufficientStockException;
import com.organicsattva.exception.ProcessingNotFoundException;
import com.organicsattva.repository.ProcessingRepository;
import com.organicsattva.repository.ProcessingStatusRepository;
import com.organicsattva.repository.ProductStatusRepository;
import com.organicsattva.repository.VendorRepository;

@RestController
@RequestMapping("/api/v1/auth")
//@CrossOrigin("http://122.201.127.81:3000")
@CrossOrigin("http://localhost:3000")
public class ProcessingController {

	 @Autowired
	 private ProcessingRepository processingRepository;

	 @Autowired
	 private VendorRepository vendorRepository; 
	    
	 @Autowired
	 private ProductStatusRepository productStatusRepository; 
	

	 @Autowired
     private ProcessingStatusRepository processingStatusRepository;
	 
    @PostMapping("/processing")
    Processing newProcessing(@RequestBody Processing newProcessing) {
    	
    	newProcessing.calculateSutaTotal();
    	newProcessing.calculateFiveSutaTotal();
    	double totalCost = newProcessing.getSixsutaTotal()
                + newProcessing.getFivehalfsutaTotal()
                + newProcessing.getFivesutaTotal()
                + newProcessing.getFoursevntifysutaTotal()
                + newProcessing.getFourhalfsutaTotal()
                + newProcessing.getUlwaTotal()
                + newProcessing.getMurrahTotal()
                + newProcessing.getThuriTotal()
                + newProcessing.getBhushaTotal();
    	newProcessing.setTotalcost(totalCost);
    	
    	
    	 updateProductStatus(newProcessing);
    	 
    	 String productName = newProcessing.getProductName();
    	    double processingWeight = newProcessing.getTotalweight();

    	    // Find the corresponding inventory item
    	    ProductStatus inventoryItem = productStatusRepository.findByProductName(productName);

    	    if (inventoryItem != null) {
    	        // Deduct the processing weight from the inventory's stock weight
    	        double currentStockWeight = inventoryItem.getStockWeight();
    	        
    	        
    	        if (currentStockWeight >= processingWeight) {
    	        double updatedStockWeight = currentStockWeight - processingWeight;
    	        inventoryItem.setStockWeight(updatedStockWeight);

    	        // Save the updated inventory item
    	        productStatusRepository.save(inventoryItem);
    	    } else {
                // Throw an exception for insufficient stock
                throw new InsufficientStockException("Insufficient stock for processing: " + productName);
            }
    	    }
    	return processingRepository.save(newProcessing);
    }

    
    
    @GetMapping("/processing/stockstatus")
    List<ProcessingStatus> getAllProcessingStatus() {
        return processingStatusRepository.findAll();
    }
    
    
   
    
    private void updateProductStatus(Processing processing) {
        // Iterate through the products in the Processing entity
        updateProductStatusForProduct(processing.getSixsuta(), processing.getSixsutaQuantity());
        updateProductStatusForProduct(processing.getFivehalfsuta(), processing.getFivehalfsutaQuantity());
        updateProductStatusForProduct(processing.getFivesuta(), processing.getFivesutaQuantity());
        updateProductStatusForProduct(processing.getFoursevntifysuta(), processing.getFoursevntifysutaQuantity());
        updateProductStatusForProduct(processing.getFourhalfsuta(), processing.getFourhalfsutaQuantity());
        updateProductStatusForProduct(processing.getUlwa(), processing.getUlwaQuantity());
        updateProductStatusForProduct(processing.getMurrah(), processing.getMurrahQuantity());
        updateProductStatusForProduct(processing.getThuri(), processing.getThuriQuantity());
        updateProductStatusForProduct(processing.getBhusha(), processing.getBhushaQuantity());
    }

    private void updateProductStatusForProduct(String productName, double quantity) {
        if (productName != null) {
            ProcessingStatus processingStatus = processingStatusRepository.findByProductName(productName);
            if (processingStatus == null) {
                // If the product doesn't exist, create a new entry in ProductStatus
            	processingStatus = new ProcessingStatus(productName, quantity);
            } else {
                // If the product exists, update its stock weight by adding the quantity
                double currentStock = processingStatus.getProcessingStockWeight();
                processingStatus.setProcessingStockWeight(currentStock + quantity);
            }
            if (processingStatus.getProcessingStockWeight() <= 50) {
                processingStatus.setStatus("Insufficient Stock");
            } else if (processingStatus.getProcessingStockWeight() <= 100) {
                processingStatus.setStatus("Low Stock");
            } else {
                processingStatus.setStatus("In Stock");
            }
            processingStatusRepository.save(processingStatus);
        }
    }

    @GetMapping("/processings")
    List<Processing> getAllProcessings() {
        return processingRepository.findAll();
    }

    @GetMapping("/processing/{id}")
    Processing getProcessingById(@PathVariable Long id) {
        return processingRepository.findById(id)
                .orElseThrow(() -> new ProcessingNotFoundException(id));
    }

    @PutMapping("/processing/{id}")
    Processing updateProcessing(@RequestBody Processing newProcessing, @PathVariable Long id) {
    	  newProcessing.calculateSutaTotal();
    	return processingRepository.findById(id)
                .map(processing -> {
                    
                    processing.setSixsutaQuantity(newProcessing.getSixsutaQuantity());
                 
                    processing.setSixsutaPrice(newProcessing.getSixsutaPrice());
              
                    processing.setFivehalfsutaQuantity(newProcessing.getFivehalfsutaQuantity());
                  
                    processing.setFivehalfsutaTotal(newProcessing.getFivehalfsutaTotal());
                    
                    processing.setFivesutaQuantity(newProcessing.getFivesutaQuantity());
                   
                    processing.setFivesutaPrice(newProcessing.getFivesutaPrice());
                    
                    processing.setFoursevntifysutaQuantity(newProcessing.getFoursevntifysutaQuantity());
                   
                    processing.setFoursevntifysutaPrice(newProcessing.getFoursevntifysutaPrice());
                    
                    processing.setFourhalfsutaQuantity(newProcessing.getFourhalfsutaQuantity());
                    
                    processing.setFourhalfsutaPrice(newProcessing.getFourhalfsutaPrice());
                    
                    processing.setUlwaQuantity(newProcessing.getUlwaQuantity());
                    
                    processing.setUlwaPrice(newProcessing.getUlwaPrice());
                    
                    processing.setMurrahQuantity(newProcessing.getMurrahQuantity());
                    
                    processing.setMurrahPrice(newProcessing.getMurrahPrice());
                    
                    processing.setThuriQuantity(newProcessing.getThuriQuantity());
                   
                    processing.setThuriPrice(newProcessing.getThuriPrice());
                    
                    processing.setBhushaQuantity(newProcessing.getBhushaQuantity());
                   
                    processing.setBhushaPrice(newProcessing.getBhushaPrice());
                    processing.setTotalweight(newProcessing.getTotalweight());
                    processing.setTotalcost(newProcessing.getTotalcost());
                    processing.setInventoryCost(newProcessing.getInventoryCost());
                    double totalCost = newProcessing.getSixsutaTotal()
                            + newProcessing.getFivehalfsutaTotal()
                            + newProcessing.getFivesutaTotal()
                            + newProcessing.getFoursevntifysutaTotal()
                            + newProcessing.getFourhalfsutaTotal()
                            + newProcessing.getUlwaTotal()
                            + newProcessing.getMurrahTotal()
                            + newProcessing.getThuriTotal()
                            + newProcessing.getBhushaTotal();
                    processing.setTotalcost(totalCost);
                    return processingRepository.save(processing);
                }).orElseThrow(() -> new ProcessingNotFoundException(id));
    }

    @DeleteMapping("/processing/{id}")
    String deleteProcessing(@PathVariable Long id){
        if(!processingRepository.existsById(id)){
            throw new ProcessingNotFoundException(id);
        }
        processingRepository.deleteById(id);
        return "Processing with id " + id + " has been deleted successfully.";
    }
}
