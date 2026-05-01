package com.rama.payload.dto;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import lombok.Data;

import java.time.LocalTime;
import java.util.List;

@Data
public class SalonDTO {

    private Long id;
    private String name;
    private List<String> images;
    private String address;
    private String city;
    private String email;
    private String phoneNumber;
    private Long ownerId;
    private LocalTime openingTime;
    private LocalTime closingTime;
}
