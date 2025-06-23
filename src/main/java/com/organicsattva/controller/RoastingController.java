package com.organicsattva.controller;
import java.util.List;
import java.util.stream.Collectors;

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

import com.organicsattva.entity.ProcessingStatus;
import com.organicsattva.entity.Roasting;
import com.organicsattva.entity.RoastingStatus;
import com.organicsattva.exception.InsufficientStockException;
import com.organicsattva.repository.ProcessingStatusRepository;
import com.organicsattva.repository.RoastingRepository;
import com.organicsattva.repository.RoastingStatusRepository;

@RestController
@RequestMapping("api/v1/auth/roasting")
@CrossOrigin("http://localhost:3000")
public class RoastingController {

    private final RoastingRepository roastingRepository;
    private final ProcessingStatusRepository processingStatusRepository;
    private final RoastingStatusRepository roastingStatusRepository;

    @Autowired
    public RoastingController(
        RoastingRepository roastingRepository,
        ProcessingStatusRepository processingStatusRepository,
        RoastingStatusRepository roastingStatusRepository
    ) {
        this.roastingRepository = roastingRepository;
        this.processingStatusRepository = processingStatusRepository;
        this.roastingStatusRepository=roastingStatusRepository;
    }

    @GetMapping
    public List<Roasting> getAllRoastings() {
        return roastingRepository.findAll();
    }
    @GetMapping("/stockstatus")
    List<RoastingStatus> getAllRoastingStatus() {
        return roastingStatusRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Roasting getRoastingById(@PathVariable Long id) {
        return roastingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Roasting not found with id: " + id));
    }

    @PostMapping
    public Roasting createRoasting(@RequestBody Roasting roasting) {
        // Check if the productName exists in ProcessingStatus
        ProcessingStatus processingStatus = processingStatusRepository.findByProductName(roasting.getProductName());

        if (processingStatus != null) {
            // Check if there's enough stock in ProcessingStatus
            double currentStockWeight = processingStatus.getProcessingStockWeight();
            double dryMakhanaWeight = roasting.getDryMakhanaWeight();

            if (currentStockWeight >= dryMakhanaWeight) {
                // Update the processing stock weight by subtracting DryMakhanaWeight
                double newStockWeight = currentStockWeight - dryMakhanaWeight;
                processingStatus.setProcessingStockWeight(newStockWeight);
                processingStatusRepository.save(processingStatus);
            } else {
                // Throw an exception for insufficient stock
                throw new InsufficientStockException("Insufficient stock in ProcessingStatus for productName: " + roasting.getProductName());
            }
        } else {
            // If productName doesn't exist, create a new entry with a negative stock weight
            ProcessingStatus newProcessingStatus = new ProcessingStatus(
                roasting.getProductName(),
                -roasting.getRoastedWeight()
            );
            processingStatusRepository.save(newProcessingStatus);
        }

        RoastingStatus roastingStatus = roastingStatusRepository.findByProductName(roasting.getProductName());

        if (roastingStatus == null) {
            // If productName doesn't exist in RoastingStatus, create a new entry with the initial stock weight
            roastingStatus = new RoastingStatus(
                roasting.getProductName(),
                roasting.getRoastedWeight()
            );
        } else {
            // Update the roasting stock weight by adding roastedWeight
            double newRoastingStockWeight = roastingStatus.getRoastingStockWeight() + roasting.getRoastedWeight();
            roastingStatus.setRoastingStockWeight(newRoastingStockWeight);
        }

        // Set the status based on the roasting stock weight
        if (roastingStatus.getRoastingStockWeight() >= 50 && roastingStatus.getRoastingStockWeight() <= 100) {
            roastingStatus.setStatus("Low Stock");
        } else if (roastingStatus.getRoastingStockWeight() > 100) {
            roastingStatus.setStatus("In Stock");
        } else {
            roastingStatus.setStatus("Insufficient Stock");
        }

        // Save the roasting status
        roastingStatusRepository.save(roastingStatus);

        // Save the roasting record
        return roastingRepository.save(roasting);
    }



    @PutMapping("/{id}")
    public Roasting updateRoasting(@PathVariable Long id, @RequestBody Roasting updatedRoasting) {
        return roastingRepository.findById(id)
                .map(roasting -> {
                    roasting.setProductName(updatedRoasting.getProductName());
                    roasting.setDryMakhanaWeight(updatedRoasting.getDryMakhanaWeight());
                    roasting.setDryPrice(updatedRoasting.getDryPrice());
                    roasting.setRoastedWeight(updatedRoasting.getRoastedWeight());
                
                    return roastingRepository.save(roasting);
                })
                .orElseThrow(() -> new RuntimeException("Roasting not found with id: " + id));
    }

    @DeleteMapping("/{id}")
    public void deleteRoasting(@PathVariable Long id) {
        roastingRepository.deleteById(id);
    }

    @GetMapping("/product-names")
    public List<String> getAllProductNames() {
        List<ProcessingStatus> processingStatusList = processingStatusRepository.findAll();
        return processingStatusList.stream()
                .map(ProcessingStatus::getProductName)
                .collect(Collectors.toList());
    }
}
