package com.organicsattva.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.organicsattva.entity.Warehouse;



public interface WarehouseRepository extends JpaRepository<Warehouse,Long> {

	Warehouse findByWarehouseId(String warehouseId);
}