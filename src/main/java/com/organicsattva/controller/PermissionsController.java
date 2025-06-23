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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.organicsattva.entity.Permissions;
import com.organicsattva.repository.PermissionsRepository;

@RestController
@RequestMapping("api/v1/auth/permissions")
@CrossOrigin("http://localhost:3000")
public class PermissionsController {
    private final PermissionsRepository permissionsRepository;

    @Autowired
    public PermissionsController(PermissionsRepository permissionsRepository) {
        this.permissionsRepository = permissionsRepository;
    }

    // Create a new permission
    @PostMapping("/create")
    public Permissions createPermission(@RequestBody Permissions permission) {
        return permissionsRepository.save(permission);
    }

    // Get a permission by ID
    @GetMapping("/{id}")
    public Permissions getPermission(@PathVariable Long id) {
        return permissionsRepository.findById(id).orElse(null);
    }

    // Get all permissions
    @GetMapping("/alll")
    public List<Permissions> getAllPermissions() {
        return permissionsRepository.findAll();
    }

    // Update a permission
    @PutMapping("/{id}/updatePermission")
    public Permissions updatePermissionStatus(@PathVariable Long id, @RequestBody Permissions updatedPermission) {
        return permissionsRepository.findById(id)
                .map(permission -> {
                    permission.setEmail(updatedPermission.getEmail());
                    permission.setInventory(updatedPermission.getInventory());
                    permission.setSales(updatedPermission.getSales());
                    permission.setProduction(updatedPermission.getProduction());
                    permission.setProcessing(updatedPermission.getProcessing());
                    
                    
                    permission.setRoasting(updatedPermission.getRoasting());
                    permission.setMixing(updatedPermission.getMixing());
                    permission.setPackaging(updatedPermission.getPackaging());
                    permission.setTransaction(updatedPermission.getTransaction());
                    
                    
                    permission.setInventorystatus(updatedPermission.getInventorystatus());
                    permission.setCustomer(updatedPermission.getCustomer());
                    permission.setVendor(updatedPermission.getVendor());
                    permission.setWarehouse(updatedPermission.getWarehouse());
                    return permissionsRepository.save(permission);
                })
                .orElse(null);
    }

    // Delete a permission by ID
    @DeleteMapping("/{id}")
    public void deletePermission(@PathVariable Long id) {
        permissionsRepository.deleteById(id);
    }
    
    @GetMapping("/findByEmail")
    public List<Permissions> findByEmail(@RequestParam String email) {
        return permissionsRepository.findByEmail(email);
    }
    
    @GetMapping("/getInventoryPermission")
    public Boolean getInventoryPermissionByEmail(@RequestParam String email) {
        List<Permissions> permissionsList = permissionsRepository.findByEmail(email);
        
        if (!permissionsList.isEmpty()) {
            // Assuming there's only one entry per email in the database
            Permissions userPermissions = permissionsList.get(0);
            return userPermissions.getInventory();
        } else {
            // Handle the case where the email is not found
            return false; // You can return false or handle it differently based on your requirements
        }
    }

    
}
