//package com.organicsattva.registration.controller;
// 
//
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.organicsattva.registration.entity.Packet;
//import com.organicsattva.registration.repository.PacketRepository;
//
//
//@RestController
//@CrossOrigin("http://localhost:3000")
//@RequestMapping("/packets")
//public class PacketController {
//    private final PacketRepository packetRepository;
//
//    @Autowired
//    public PacketController(PacketRepository packetRepository) {
//        this.packetRepository = packetRepository;
//    }
//
//    @GetMapping("/")
//    public List<Packet> getAllPackets() {
//        return packetRepository.findAll();
//    }
//
//    @PostMapping("/createpacket")
//    public Packet createPacket(@RequestBody Packet packet) {
//    	 packet.setPacketWeightKg(packet.getPacketWeight() / 1000.0);
//        return packetRepository.save(packet);
//    }
//
//    @GetMapping("/{id}")
//    public Packet getPacketById(@PathVariable Long id) {
//        return packetRepository.findById(id)
//                .orElseThrow(() -> new IllegalArgumentException("Packet not found with id: " + id));
//    }
////    @GetMapping("/allpacketnames")
////    public List<String> getAllPacketNames() {
////        List<String> packetNames = packetRepository.findAll().stream()
////            .map(Packet::getPacketName)
////            .collect(Collectors.toList());
////        return packetNames;
////    }
//    @GetMapping("/allpacketnames")
//    public List<Map<String, Object>> getAllPacketNamesWithWeight() {
//        List<Map<String, Object>> packetInfoList = packetRepository.findAll().stream()
//            .map(packet -> {
//                Map<String, Object> packetInfo = new HashMap<>();
//                packetInfo.put("packetName", packet.getPacketName());
//                packetInfo.put("packetWeight", packet.getPacketWeight());
//                return packetInfo;
//            })
//            .collect(Collectors.toList());
//        return packetInfoList;
//    }
//
//    @PostMapping("/packetweight")
//    public Double getPacketWeightByName(@RequestBody Map<String, String> requestBody) {
//        String packetName = requestBody.get("packetName");
//        Packet packet = packetRepository.findByPacketName(packetName);
//        if (packet != null) {
//            return packet.getPacketWeight(); // Convert to grams
//        } else {
//            throw new IllegalArgumentException("Packet not found with name: " + packetName);
//        }
//    }
//
//
//    @PutMapping("/{id}")
//    public Packet updatePacket(@PathVariable Long id, @RequestBody Packet updatedPacket) {
//        return packetRepository.findById(id)
//                .map(packet -> {
//                    packet.setPacketName(updatedPacket.getPacketName());
//                    packet.setPacketWeight(updatedPacket.getPacketWeight());
//                    packet.setDate(updatedPacket.getDate());
//                    packet.setPacketWeightKg(updatedPacket.getPacketWeight()/1000.0);
//                    return packetRepository.save(packet);
//                })
//                .orElseThrow(() -> new IllegalArgumentException("Packet not found with id: " + id));
//    }
//
//    @DeleteMapping("/{id}")
//    public void deletePacket(@PathVariable Long id) {
//        packetRepository.deleteById(id);
//    }
//}
package com.organicsattva.controller;
 


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

import com.organicsattva.entity.Packet;
import com.organicsattva.repository.PacketRepository;


@RestController
//@CrossOrigin("http://122.201.127.81:3000")
@CrossOrigin("http://localhost:3000")
@RequestMapping("api/v1/auth/packets")
public class PacketController {

    private final PacketRepository packetRepository;

    @Autowired
    public PacketController(PacketRepository packetRepository) {
        this.packetRepository = packetRepository;
    }

    @GetMapping
    public ResponseEntity<List<Packet>> getAllPackets() {
        List<Packet> packets = packetRepository.findAll();
        return new ResponseEntity<>(packets, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Packet> getPacketById(@PathVariable Long id) {
        Optional<Packet> optionalPacket = packetRepository.findById(id);
        if (optionalPacket.isPresent()) {
            return new ResponseEntity<>(optionalPacket.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<Packet> createPacket(@RequestBody Packet packet) {
        Packet createdPacket = packetRepository.save(packet);
        return new ResponseEntity<>(createdPacket, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Packet> updatePacket(@PathVariable Long id, @RequestBody Packet packet) {
        Optional<Packet> optionalPacket = packetRepository.findById(id);
        if (optionalPacket.isPresent()) {
            Packet updatedPacket = optionalPacket.get();
            updatedPacket.setProductCode(packet.getProductCode());
            updatedPacket.setProductName(packet.getProductName());
            updatedPacket.setQuantity(packet.getQuantity());
            updatedPacket.setMrp(packet.getMrp());
            updatedPacket.setGst(packet.getGst());
            updatedPacket.setDbprice(packet.getDbprice());

            Packet savedPacket = packetRepository.save(updatedPacket);
            return new ResponseEntity<>(savedPacket, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePacket(@PathVariable Long id) {
        Optional<Packet> optionalPacket = packetRepository.findById(id);
        if (optionalPacket.isPresent()) {
            packetRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}