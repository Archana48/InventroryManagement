package com.organicsattva.controller;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.organicsattva.entity.Inventory;
import com.organicsattva.entity.ProductStatus;
import com.organicsattva.entity.Transaction;
import com.organicsattva.entity.Vendor;
import com.organicsattva.entity.Warehouse;
import com.organicsattva.exception.InventoryNotFoundException;
import com.organicsattva.repository.InventoryRepository;
import com.organicsattva.repository.ProductStatusRepository;
import com.organicsattva.repository.TransactionRepository;
import com.organicsattva.repository.VendorRepository;
import com.organicsattva.repository.WarehouseRepository;


@RestController
@RequestMapping("/api/v1/auth")
//@CrossOrigin("http://122.201.127.81:3000")
@CrossOrigin("http://localhost:3000")
public class InventoryController {

    @Autowired
    private InventoryRepository inventoryRepository;
   
    @Autowired
    private VendorRepository vendorRepository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private TransactionRepository transactionRepository;
    
    @Autowired
    private ProductStatusRepository productStatusRepository;
    
    @PostMapping("/inventory")
    Inventory newInventory(@RequestBody Inventory newUser) {
        LocalDate currentDate = LocalDate.now();
        LocalDate providedDate = newUser.getDate();

        if (providedDate.isAfter(currentDate)) {
            throw new IllegalArgumentException("Date cannot be after the current date");
        }

        double totalWeightKg = newUser.getTotalWeightKg();
        double totalWeightGrams = totalWeightKg * 1000;
        long batchDifference = (newUser.getBatchsize() + 1) - newUser.getBatchcode();
        BigDecimal totalWeight = BigDecimal.valueOf(totalWeightKg);
        BigDecimal batchDiff = BigDecimal.valueOf(batchDifference);

        BigDecimal averageWeightKg = totalWeight.divide(batchDiff, 3, RoundingMode.HALF_UP);

        double averageWeightGrams = averageWeightKg.doubleValue() * 1000;

        // Create a new product and associate it with the vendor
      
        
        ProductStatus productStatus = productStatusRepository.findById(newUser.getProductName())
                .orElse(new ProductStatus());
        productStatus.setProductName(newUser.getProductName());
        double updatedStockWeight = productStatus.getStockWeight() + totalWeightKg;
        productStatus.setStockWeight(updatedStockWeight);
        productStatus.setStatus(calculateStatus(updatedStockWeight)); 
        productStatusRepository.save(productStatus);

        newUser.setAverageWeightKg(averageWeightKg.doubleValue());
        newUser.setAverageWeightGm(averageWeightGrams);
        
        
        Inventory newInventoryItem = new Inventory();
        Vendor vendorr = vendorRepository.findByVendorId(newUser.getVendorId());
        
        if (vendorr != null) {
            newUser.setVendorName(newUser.getVendorName());
            newInventoryItem.setVendorName(vendorr.getVendorName());
        } else {
            throw new IllegalArgumentException("Vendor with id " + newUser.getVendorId() + " not found.");
        }
        newInventoryItem.setVendorId(newUser.getVendorId());
        newInventoryItem.setWarehouseId(newUser.getWarehouseId());
        newInventoryItem.setDate(newUser.getDate());
        newInventoryItem.setBatchcode(newUser.getBatchcode());
        newInventoryItem.setBatchsize(newUser.getBatchsize());
        newInventoryItem.setTotalWeightKg(totalWeightKg);
        newInventoryItem.setTotalWeightGm(totalWeightGrams);
        newInventoryItem.setAverageWeightKg(averageWeightKg.doubleValue());
        newInventoryItem.setAverageWeightGm(averageWeightGrams);
        newInventoryItem.setProductName(newUser.getProductName()); // Set product name
        newInventoryItem.setInventoryCost(newUser.getInventoryCost());
        newInventoryItem = inventoryRepository.save(newInventoryItem);

        Transaction newTransaction = new Transaction();
        newTransaction.setTransactionId(newUser.getId());
        newTransaction.setVendorId(newUser.getVendorId());
        newTransaction.setWarehouseId(newUser.getWarehouseId());
        newTransaction.setDate(newUser.getDate());
        newTransaction.setTotalWeight(totalWeightKg);
        newTransaction.setStockWeight(updatedStockWeight);
        newTransaction.setStatus("PURCHASED");

        Vendor vendor = vendorRepository.findByVendorId(newUser.getVendorId());
        Warehouse warehouse = warehouseRepository.findByWarehouseId(newUser.getWarehouseId());
        
        if (vendor != null && warehouse != null) {
            newTransaction.setVendorName(vendor.getVendorName());
            newTransaction.setWarehouseName(warehouse.getWarehousename());
        }

        // Set the product name in the transaction
        newTransaction.setProductName(newUser.getProductName());

        newTransaction = transactionRepository.save(newTransaction);

        List<Inventory> allInventory = inventoryRepository.findAll();
        double stockWeight = allInventory.stream()
                .mapToDouble(Inventory::getTotalWeightKg)
                .sum();
        newInventoryItem.setStockWeight(stockWeight);

        // Update the product name in the inventory item
        newInventoryItem.setProductName(newUser.getProductName());

        newTransaction.setStockWeight(updatedStockWeight);

        newInventoryItem = inventoryRepository.save(newInventoryItem);

        return newInventoryItem;
    }

    private String calculateStatus(double stockWeight) {
        if (stockWeight >= 0 && stockWeight <= 100) {
            return "Insufficient stock";
        } else if (stockWeight > 100 && stockWeight <= 200) {
            return "Low stock";
        } else {
            return "In stock";
        }
    }

    @GetMapping("/inventorys")
    List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    @GetMapping("/inventory/{id}")
    Inventory getInventoryById(@PathVariable Long id) {
        return inventoryRepository.findById(id)
                .orElseThrow(() -> new InventoryNotFoundException(id));
    }

    @PutMapping("/inventory/{id}")
    Inventory updateInventory(@RequestBody Inventory newUser, @PathVariable Long id) {
        LocalDate currentDate = LocalDate.now();
        LocalDate providedDate = newUser.getDate();

        if (providedDate.isAfter(currentDate)) {
            throw new IllegalArgumentException("Date cannot be after the current date");
        }

        Inventory updatedInventory = inventoryRepository.findById(id)
                .orElseThrow(() -> new InventoryNotFoundException(id));
        updatedInventory.setVendorId(newUser.getVendorId());
        updatedInventory.setWarehouseId(newUser.getWarehouseId());
        updatedInventory.setDate(newUser.getDate());
        updatedInventory.setBatchcode(newUser.getBatchcode());
        updatedInventory.setBatchsize(newUser.getBatchsize());
        updatedInventory.setTotalWeightKg(newUser.getTotalWeightKg());
        updatedInventory.setTotalWeightGm(newUser.getTotalWeightKg() * 1000);
        
        
        long batchDifference = newUser.getBatchsize()-newUser.getBatchcode();
        double averageWeightKg = newUser.getTotalWeightKg() / batchDifference;
        double averageWeightGrams = averageWeightKg * 1000;
        updatedInventory.setAverageWeightKg(averageWeightKg);
        updatedInventory.setAverageWeightGm(averageWeightGrams);
        updatedInventory.setInventoryCost(newUser.getInventoryCost());
        return inventoryRepository.save(updatedInventory);
    }

    @DeleteMapping("/inventory/{id}")
    String deleteInventory(@PathVariable Long id){
        if(!inventoryRepository.existsById(id)){
            throw new InventoryNotFoundException(id);
        }
        inventoryRepository.deleteById(id);
        return  "Product with id "+id+" has been deleted success.";
    }
    @GetMapping("/inventory/productNames")
    public List<String> getProductNamesFromInventory() {
        List<String> productNames = inventoryRepository.findDistinctProductNames();
        return productNames;
    }
   
   
    @GetMapping("/inventory/totalWeightKgOptions")
    public List<Double> getTotalWeightKgOptions(@RequestParam("vendorId") String vendorId) {
        List<Double> totalWeightKgOptions = inventoryRepository.findDistinctTotalWeightKgByVendorId(vendorId);
        return totalWeightKgOptions;
    }

    // Endpoint to fetch distinct batchCode options based on vendorId
    @GetMapping("/inventory/batchCodeOptions")
    public List<Integer> getBatchCodeOptions(@RequestParam("vendorId") String vendorId) {
        List<Integer> batchCodeOptions = inventoryRepository.findDistinctBatchCodeByVendorId(vendorId);
        return batchCodeOptions;
    }



}
