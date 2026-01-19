package com.mt.entity;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String serviceName;
    private String userName;
    private String bookingDate;
    
    private String address;
    private String mobile;
    @Column(nullable = false)
    private String status;
    
}

