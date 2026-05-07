package com.vanopt.vanoptassignment.entity;
import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@Entity
@Table(name="optimization_request")
public class OptimizationRequestEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "max_volume",nullable = false)
    private int maxVolume;
    @Column(name = "total_volume",nullable = false)
    private int totalVolume;
    @Column(name="total_revenue",nullable = false)
    private int totalRevenue;
    @Column(name="created_at",nullable = false)
    private Instant createdAt;

}
