package com.klef.fsad.exam.service;

import java.util.List;
import com.klef.fsad.exam.entity.Shipment;

public interface ShipmentService {
    String addShipment(Shipment shipment);
    String updateShipment(Shipment shipment);
    String deleteShipment(int shipmentId);
    List<Shipment> displayAll();
    Shipment displayById(int shipmentId);
    long shipmentCount();
}