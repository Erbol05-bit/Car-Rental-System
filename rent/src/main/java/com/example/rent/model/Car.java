package com.example.rent.model;

import jakarta.persistence.*;
import lombok.Data;

import java.awt.*;
import java.util.List;

@Entity
@Table(name = "cars")
@Data
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand;
    private String model;
    private Integer year;
    private Double pricePerDay;
    private String status; // AVAILABLE, RENTED, MAINTENANCE

    // Один автомобиль → много бронирований
    @OneToMany(mappedBy = "car")
    private List<Booking> bookings;
}
