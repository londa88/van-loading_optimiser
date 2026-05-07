package com.vanopt.vanoptassignment.dto;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class OptimizationRequest {
    @Positive
    private int maxVolume;
    @NotEmpty
    private List<AvailableShipmentDto> availableShipments;
}
