package com.vanopt.vanoptassignment.dto;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;


@NoArgsConstructor
@AllArgsConstructor
@Data
public class AvailableShipmentDto {
    @Positive
    private int volume;
    @Positive
    private int revenue;
    @NotBlank
    private String name;

}
