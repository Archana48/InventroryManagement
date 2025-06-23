package com.organicsattva.controller;

import java.util.List;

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

import com.organicsattva.entity.PackagingStatus;
import com.organicsattva.entity.ProductStatus;
import com.organicsattva.entity.Sales;
import com.organicsattva.entity.Transaction;
import com.organicsattva.entity.Warehouse;
import com.organicsattva.exception.InsufficientStockException;
import com.organicsattva.repository.PackagingStatusRepository;
import com.organicsattva.repository.ProductStatusRepository;
import com.organicsattva.repository.SalesRepository;
import com.organicsattva.repository.TransactionRepository;
import com.organicsattva.repository.WarehouseRepository;

@RestController
@RequestMapping("api/v1/auth/sales")
@CrossOrigin("http://localhost:3000")
public class SalesController {

    @Autowired
    private SalesRepository salesRepository;
    
    @Autowired
    private PackagingStatusRepository packagingStatusRepository;
    
    @Autowired
    private ProductStatusRepository productStatusRepository;
    

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private TransactionRepository transactionRepository;


    // Get all sales
    @GetMapping
    public List<Sales> getAllSales() {
        return salesRepository.findAll();
    }

    // Create a new sale
    

    // Create a new sale
    @PostMapping
    public ResponseEntity<Sales> createSale(@RequestBody Sales sales) {
        // Calculate the totalProduct before saving the Sales entity
        sales.setTotalProduct(sales.getUnit() * sales.getQuantityPerUnit());

        Sales savedSale = salesRepository.save(sales);

        // Deduct the totalProduct from packetQuantity in PackagingStatus
        PackagingStatus packagingStatus = packagingStatusRepository.findByProductName(sales.getProductName());
        
        double tProduct=sales.getTotalProduct();
        double pQuantity=packagingStatus.getPacketQuantity();
        if (packagingStatus != null) {
        	
        	if(tProduct<=pQuantity) {
            double updatedPacketQuantity = pQuantity - tProduct;
            packagingStatus.setPacketQuantity(updatedPacketQuantity);
            packagingStatusRepository.save(packagingStatus);
            }else {
            	throw new InsufficientStockException("Insufficient stock in Packaging for productName: " + sales.getProductName());
            }
        }

        
        Transaction newTransaction = new Transaction();

        newTransaction.setVendorName(savedSale.getCustomerName());
        newTransaction.setDate(savedSale.getSaleDate());
        newTransaction.setTotalWeight(savedSale.getTotalWeightkg()); // Assuming totalProduct represents the weight for sales
        newTransaction.setStatus("SALES");
        newTransaction.setProductName(savedSale.getProductName());


        Warehouse warehouse = warehouseRepository.findByWarehouseId(savedSale.getWarehouseName());

        if (warehouse != null) {
            newTransaction.setWarehouseName(warehouse.getWarehousename());
        }

        newTransaction = transactionRepository.save(newTransaction);

        return ResponseEntity.ok(savedSale);
    }


    // Get a sale by ID
    @GetMapping("/{id}")
    public ResponseEntity<Sales> getSaleById(@PathVariable Long id) {
        Sales sales = salesRepository.findById(id).orElse(null);
        if (sales != null) {
            return ResponseEntity.ok(sales);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Update a sale by ID
    @PutMapping("/{id}")
    public ResponseEntity<Sales> updateSale(@PathVariable Long id, @RequestBody Sales updatedSales) {
        Sales sales = salesRepository.findById(id).orElse(null);
        if (sales != null) {
            sales.setProductName(updatedSales.getProductName());
            sales.setCustomerName(updatedSales.getCustomerName());
            sales.setWarehouseName(updatedSales.getWarehouseName());
            sales.setSaleDate(updatedSales.getSaleDate());
            sales.setDescription(updatedSales.getDescription());
            sales.setUnit(updatedSales.getUnit());
            sales.setQuantityPerUnit(updatedSales.getQuantityPerUnit());
            sales.setTotalWeightgm(updatedSales.getTotalWeightgm());
            sales.setTotalWeightkg(updatedSales.getTotalWeightkg());
            sales.setProductWeight(updatedSales.getProductWeight());
            sales.setTotalProduct(updatedSales.getUnit()*updatedSales.getQuantityPerUnit());

            Sales updatedSale = salesRepository.save(sales);
            return ResponseEntity.ok(updatedSale);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete a sale by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSale(@PathVariable Long id) {
        Sales sales = salesRepository.findById(id).orElse(null);
        if (sales != null) {
            salesRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/stockstatus")
    List<ProductStatus> getAllProductStatus() {
        return productStatusRepository.findAll();
    }
    @GetMapping("/total-sales")
    public Long getTotalSales() {
        return salesRepository.count();
    }
}