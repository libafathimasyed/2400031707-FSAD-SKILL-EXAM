package com.klef.fsad.exam.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.klef.fsad.exam.entity.Shipment;
import com.klef.fsad.exam.service.ShipmentService;

@RestController
@RequestMapping("shipapi")
public class ShipmentController {
    @Autowired
    private ShipmentService service;

    @PostMapping("add")
    public ResponseEntity<String> addShipment(@RequestBody Shipment s) {
        String output = service.addShipment(s);
        if (output.startsWith("Shipment added")) {
            return ResponseEntity.status(201).body(output);
        }
        return ResponseEntity.badRequest().body(output);
    }

    @PutMapping("update")
    public ResponseEntity<String> updateShipment(@RequestBody Shipment s) {
        String output = service.updateShipment(s);
        if (output.startsWith("Shipment updated")) {
            return ResponseEntity.ok(output);
        }
        return ResponseEntity.status(404).body(output);
    }

    @GetMapping("display")
    public ResponseEntity<List<Shipment>> displayAll() {
        return ResponseEntity.ok().body(service.displayAll());
    }

    @GetMapping("display/{sid}")
    public ResponseEntity<?> displayById(@PathVariable("sid") int sid) {
        Shipment s = service.displayById(sid);
        if (s != null) {
            return ResponseEntity.ok(s);
        } else {
            return ResponseEntity.status(404).body("ID not found");
        }
    }

    @DeleteMapping("delete")
    public ResponseEntity<String> deleteShipment(@RequestParam int shipmentId) {
        String output = service.deleteShipment(shipmentId);
        if (output.startsWith("Shipment deleted")) {
            return ResponseEntity.ok(output);
        }
        return ResponseEntity.status(404).body(output);
    }

    @GetMapping("count")
    public ResponseEntity<String> shipmentCount() {
        long c = service.shipmentCount();
        return ResponseEntity.ok("Total shipments: " + c);
    }
}