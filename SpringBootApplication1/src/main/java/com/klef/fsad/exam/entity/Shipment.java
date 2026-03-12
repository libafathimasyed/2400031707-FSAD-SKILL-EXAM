package com.klef.fsad.exam.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "shipment_table")
public class Shipment {
    @Id
    
    @Column(name = "shipment_id", nullable = false)
    private Integer shipmentId;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "shipment_date", nullable = false)
    private LocalDate date;

    @Column(name = "status", length = 50, nullable = false)
    private String status;

    @Column(name = "origin", length = 100)
    private String origin;

    @Column(name = "destination", length = 100)
    private String destination;

    @Column(name = "weight")
    private Double weight;

    public Integer getShipmentId() {
        return shipmentId;
    }
    public void setShipmentId(Integer shipmentId) {
        this.shipmentId = shipmentId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getOrigin() {
        return origin;
    }
    public void setOrigin(String origin) {
        this.origin = origin;
    }
    public String getDestination() {
        return destination;
    }
    public void setDestination(String destination) {
        this.destination = destination;
    }
    public Double getWeight() {
        return weight;
    }
    public void setWeight(Double weight) {
        this.weight = weight;
    }
    @Override
    public String toString() {
        return "Shipment [shipmentId=" + shipmentId + ", name=" + name + ", date=" + date + ", status=" + status
                + ", origin=" + origin + ", destination=" + destination + ", weight=" + weight + "]";
    }
}