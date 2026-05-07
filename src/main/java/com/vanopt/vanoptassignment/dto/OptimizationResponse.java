package com.vanopt.vanoptassignment.dto;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OptimizationResponse {
    private UUID requestId;
    private List<AvailableShipmentDto> selectedShipments;
    private int totalVolume;
    private int totalRevenue;
    private Instant createdAt;

}
