package com.organicsattva.controller;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.organicsattva.entity.Mixing;
import com.organicsattva.entity.MixingStatus;
import com.organicsattva.entity.RoastingStatus;
import com.organicsattva.exception.InsufficientStockException;
import com.organicsattva.repository.MixingRepository;
import com.organicsattva.repository.MixingStatusRepository;
import com.organicsattva.repository.RoastingStatusRepository;
//Mixing Controller
@RestController
@RequestMapping("api/v1/auth/mixing")
@CrossOrigin("http://localhost:3000")
public class MixingController {

    private final MixingRepository mixingRepository;
    private final RoastingStatusRepository roastingStatusRepository;
    private final MixingStatusRepository mixingStatusRepository;

    @Autowired
    public MixingController(
    		MixingRepository mixingRepository,
    		RoastingStatusRepository roastingStatusRepository,
    		MixingStatusRepository mixingStatusRepository
    ) {
        this.mixingRepository = mixingRepository;
        this.roastingStatusRepository = roastingStatusRepository;
        this.mixingStatusRepository=mixingStatusRepository;
    }

    @GetMapping
    public List<Mixing> getAllMixings() {
        return mixingRepository.findAll();
    }

    @GetMapping("/{id}")
    public Mixing getRoastingById(@PathVariable Long id) {
        return mixingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Roasting not found with id: " + id));
    }

    @PostMapping
    public Mixing createMixing(@RequestBody Mixing mixing) {
        // Find the RoastingStatus for the productName
        RoastingStatus roastingStatus = roastingStatusRepository.findByProductName(mixing.getProductName());

        if (roastingStatus == null) {
            throw new RuntimeException("RoastingStatus not found for productName: " + mixing.getProductName());
        }

        // Subtract roastedWeight from roastingStockWeight
        double roastedWeight = mixing.getRoastedWeight();
        double currentStockWeight = roastingStatus.getRoastingStockWeight();
        
        
        if(currentStockWeight>=roastedWeight) {
        double updatedStockWeight = currentStockWeight - roastedWeight;
        if (updatedStockWeight < 0) {
            throw new RuntimeException("Insufficient stock in RoastingStatus for productName: " + mixing.getProductName());
        }

        // Update RoastingStatus and save to the database
        roastingStatus.setRoastingStockWeight(updatedStockWeight);
        roastingStatusRepository.save(roastingStatus);
        }else {
        	throw new InsufficientStockException("Insufficient stock in RoastingStatus for productName: " + mixing.getProductName());
        }
        
        MixingStatus mixingStatus = mixingStatusRepository.findByProductName(mixing.getMixedProductName());

        if (mixingStatus == null) {
            // If the mixedProductName is not present, create a new entry
            mixingStatus = new MixingStatus();
            mixingStatus.setProductName(mixing.getMixedProductName());
            mixingStatus.setMixingStockWeight(mixing.getMixedMakhanaWeight());
        } else {
            // If the mixedProductName already exists, increase the weight
            double currentWeight = mixingStatus.getMixingStockWeight();
            double newWeight = currentWeight + mixing.getMixedMakhanaWeight();
            mixingStatus.setMixingStockWeight(newWeight);        
        }

        if (mixingStatus.getMixingStockWeight() >= 50 && mixingStatus.getMixingStockWeight() <= 100) {
        	mixingStatus.setStatus("Low Stock");
        } else if (mixingStatus.getMixingStockWeight() > 100) {
        	mixingStatus.setStatus("In Stock");
        } else {
        	mixingStatus.setStatus("Insufficient Stock");
        }
        // Save the MixingStatus entity
        mixingStatusRepository.save(mixingStatus);

        // Save the Mixing entity
        return mixingRepository.save(mixing);
    }

   
    
    
    
    @GetMapping("/stockstatus")
    List<MixingStatus> getAllMixingStatus() {
        return mixingStatusRepository.findAll();
    }
    
   

    @GetMapping("/product-names")
    public List<String> getAllProductNames() {
        List<RoastingStatus> roastingStatusList = roastingStatusRepository.findAll();
        return roastingStatusList.stream()
                .map(RoastingStatus::getProductName)
                .collect(Collectors.toList());
    }
}
