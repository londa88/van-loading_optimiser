package com.vanopt.vanoptassignment.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vanopt.vanoptassignment.dto.OptimizationRequest;
import com.vanopt.vanoptassignment.dto.AvailableShipmentDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class OptimizationControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void findsBestCombination() throws Exception {
        List<AvailableShipmentDto> dtoList = new ArrayList<>();
        dtoList.add(new AvailableShipmentDto(5, 120, "Parcel A"));
        dtoList.add(new AvailableShipmentDto(10, 200, "Parcel B"));
        dtoList.add(new AvailableShipmentDto(3, 80, "Parcel C"));
        dtoList.add(new AvailableShipmentDto(8, 160, "Parcel D"));

        OptimizationRequest optRequest = new OptimizationRequest();
        optRequest.setMaxVolume(15);
        optRequest.setAvailableShipments(dtoList);

        mockMvc.perform(post("/api/v1/optimize")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(optRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalRevenue").value(320))
                .andExpect(jsonPath("$.totalVolume").value(15))
                .andExpect(jsonPath("$.requestId").exists())
                .andExpect(jsonPath("$.createdAt").exists());
    }

    @Test
    void dtoListEmpty() throws Exception {
        OptimizationRequest optRequest = new OptimizationRequest();
        optRequest.setMaxVolume(15);
        optRequest.setAvailableShipments(new ArrayList<>());

        mockMvc.perform(post("/api/v1/optimize")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(optRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void maxVolumeIsLessThanVolume() throws Exception {
        List<AvailableShipmentDto> dtoList = new ArrayList<>();
        dtoList.add(new AvailableShipmentDto(10, 100, "Parcel A"));

        OptimizationRequest optRequest = new OptimizationRequest();
        optRequest.setMaxVolume(8);
        optRequest.setAvailableShipments(dtoList);

        mockMvc.perform(post("/api/v1/optimize")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(optRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalRevenue").value(0))
                .andExpect(jsonPath("$.totalVolume").value(0))
                .andExpect(jsonPath("$.selectedShipments").isEmpty());


    }
   @Test
    void maxVolumeIsInvalid() throws Exception{
        List<AvailableShipmentDto> dtoList = new ArrayList<>();
        dtoList.add(new AvailableShipmentDto(10,100,"Parcel A"));

        OptimizationRequest optRequest=new OptimizationRequest();
        optRequest.setMaxVolume(-1);
        optRequest.setAvailableShipments(dtoList);

        mockMvc.perform(post("/api/v1/optimize")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(optRequest)))
                .andExpect(status().isBadRequest());
    }
}