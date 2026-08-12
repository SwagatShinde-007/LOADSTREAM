package com.loadstream.backend.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "fleet_personnel")
public class Fleet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String dNum;
    private String truckNum;
    private String date; // Departure Date
    private Double tonnage;
    private String truck; // Vehicle Model
    private String origin;
    private String destination;

    @Column(updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getdNum() { return dNum; }
    public void setdNum(String dNum) { this.dNum = dNum; }
    public String getTruckNum() { return truckNum; }
    public void setTruckNum(String truckNum) { this.truckNum = truckNum; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public Double getTonnage() { return tonnage; }
    public void setTonnage(Double tonnage) { this.tonnage = tonnage; }
    public String getTruck() { return truck; }
    public void setTruck(String truck) { this.truck = truck; }
    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}