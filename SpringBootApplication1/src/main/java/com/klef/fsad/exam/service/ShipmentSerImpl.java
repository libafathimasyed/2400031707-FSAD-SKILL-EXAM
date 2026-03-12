package com.klef.fsad.exam.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.entity.Shipment;
import com.klef.fsad.exam.repo.ShipmentRepository;

@Service
public class ShipmentSerImpl implements ShipmentService {
    @Autowired
    private ShipmentRepository repo;

    @Override
    public String addShipment(Shipment shipment) {
        if (shipment.getShipmentId() == null) {
            return "Shipment ID must be provided and not null";
        }
        if (repo.existsById(shipment.getShipmentId())) {
            return "Shipment with this ID already exists";
        }
        repo.save(shipment);
        return "Shipment added successfully";
    }

    @Override
    public String updateShipment(Shipment shipment) {
        if (shipment.getShipmentId() == null) {
            return "Shipment ID must be provided for update";
        }
        Optional<Shipment> opt = repo.findById(shipment.getShipmentId());
        if (opt.isPresent()) {
            Shipment s = opt.get();
            if (shipment.getName() != null) s.setName(shipment.getName());
            if (shipment.getDate() != null) s.setDate(shipment.getDate());
            if (shipment.getStatus() != null) s.setStatus(shipment.getStatus());
            if (shipment.getOrigin() != null) s.setOrigin(shipment.getOrigin());
            if (shipment.getDestination() != null) s.setDestination(shipment.getDestination());
            if (shipment.getWeight() != null) s.setWeight(shipment.getWeight());
            repo.save(s);
            return "Shipment updated successfully";
        } else {
            return "Shipment not found for update";
        }
    }

    @Override
    public String deleteShipment(int shipmentId) {
        Optional<Shipment> opt = repo.findById(shipmentId);
        if (opt.isPresent()) {
            repo.delete(opt.get());
            return "Shipment deleted successfully";
        } else {
            return "Shipment not found for deletion";
        }
    }

    @Override
    public List<Shipment> displayAll() {
        return repo.findAll();
    }

    @Override
    public Shipment displayById(int shipmentId) {
        return repo.findById(shipmentId).orElse(null);
    }

    @Override
    public long shipmentCount() {
        return repo.count();
    }
}