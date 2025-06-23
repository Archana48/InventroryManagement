package com.organicsattva.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.organicsattva.entity.Packet;

@Repository
public interface PacketRepository extends JpaRepository<Packet, Long> {
	
	

}
