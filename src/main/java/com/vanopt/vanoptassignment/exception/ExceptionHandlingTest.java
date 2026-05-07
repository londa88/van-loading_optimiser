package com.vanopt.vanoptassignment.exception;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vanopt.vanoptassignment.dto.AvailableShipmentDto;
import com.vanopt.vanoptassignment.dto.OptimizationRequest;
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
class ExceptionHandlingTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void revenueIsNegative() throws Exception{
        List<AvailableShipmentDto> dtoList=new ArrayList<>();
        dtoList.add(new AvailableShipmentDto(10,-1,"Parcel A"));

        OptimizationRequest optRequest=new OptimizationRequest();
        optRequest.setAvailableShipments(dtoList);
        optRequest.setMaxVolume(15);

        mockMvc.perform(post("/api/v1/optimize")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(optRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());

    }

    @Test
    void volumeIsNegative() throws Exception{
        List<AvailableShipmentDto> dtoList=new ArrayList<>();
        dtoList.add(new AvailableShipmentDto(-1,100,"Parcel A"));

        OptimizationRequest optRequest=new OptimizationRequest();
        optRequest.setAvailableShipments(dtoList);
        optRequest.setMaxVolume(15);

        mockMvc.perform(post("/api/v1/optimize")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(optRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());

    }
    @Test
    void maxVolumeIsNegative() throws Exception{
        List<AvailableShipmentDto> dtoList=new ArrayList<>();
        dtoList.add(new AvailableShipmentDto(10,100,"Parcel A"));

        OptimizationRequest optRequest=new OptimizationRequest();
        optRequest.setAvailableShipments(dtoList);
        optRequest.setMaxVolume(-15);

        mockMvc.perform(post("/api/v1/optimize")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(optRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }
    @Test
    void maxVolumeIsZero() throws Exception{
        List<AvailableShipmentDto> dtoList=new ArrayList<>();
        dtoList.add(new AvailableShipmentDto(10,100,"Parcel A"));

        OptimizationRequest optRequest=new OptimizationRequest();
        optRequest.setAvailableShipments(dtoList);
        optRequest.setMaxVolume(0);

        mockMvc.perform(post("/api/v1/optimize")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(optRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

}
