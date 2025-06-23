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

import com.organicsattva.entity.Warehouse;
import com.organicsattva.exception.WarehouseNotFoundException;
import com.organicsattva.repository.WarehouseRepository;


@RestController
@RequestMapping("/api/v1/auth")
//@CrossOrigin("http://122.201.127.81:3000")
@CrossOrigin("http://localhost:3000")
public class WarehouseController {

    @Autowired
    private WarehouseRepository warehouseRepository;

    @PostMapping("/warehouse")
    Warehouse newWarehouse(@RequestBody Warehouse newUser) {
        return warehouseRepository.save(newUser);
    }

    @GetMapping("/warehouses")
    List<Warehouse> getAllWarehouse() {
        return warehouseRepository.findAll();
    }

    @GetMapping("/warehouse/{id}")
    Warehouse getWarehouseById(@PathVariable Long id) {
        return warehouseRepository.findById(id)
                .orElseThrow(() -> new WarehouseNotFoundException(id));
    }

    @PutMapping("/warehouse/{id}")
    Warehouse updateWarehouse(@RequestBody Warehouse newUser, @PathVariable Long id) {
        return warehouseRepository.findById(id)
                .map(warehouse -> {
                	warehouse.setWarehouseId(newUser.getWarehouseId());
                	warehouse.setWarehousename(newUser.getWarehousename());
                	warehouse.setWarehouseaddress(newUser.getWarehouseaddress());

                    return warehouseRepository.save(warehouse);
                }).orElseThrow(() -> new WarehouseNotFoundException(id));
    }


    @DeleteMapping("/warehouse/{id}")
    String deleteWarehouse(@PathVariable Long id){
        if(!warehouseRepository.existsById(id)){
            throw new WarehouseNotFoundException(id);
        }
        warehouseRepository.deleteById(id);
        return  "Product with id "+id+" has been deleted success.";
    }



}