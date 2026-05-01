package com.rama.controller;

import com.rama.model.Salon;
import com.rama.payload.dto.SalonDTO;
import com.rama.payload.dto.UserDTO;
import com.rama.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class SalonController {

    private final SalonService salonService;

    @PostMapping("/api/createSalon")
    public Salon createSalon(@RequestBody SalonDTO salon, UserDTO user) {
        return salonService.createSalon(salon, user);
    }

    @PutMapping("/api/updateSalon/{salonId}")
    public Salon updateSalon(@RequestBody SalonDTO salon, UserDTO user, @PathVariable Long salonId) throws Exception {
        return salonService.updateSalon(salon, user, salonId);
    }

    @GetMapping("/api/getSalonById/{salonId}")
    public Salon getSalonById(@PathVariable Long salonId) throws Exception {
        return salonService.getSalonById(salonId);
    }

    @GetMapping("/api/getSalonByOwner/{ownerId}")
    public Salon getSalonByOwnerId(@PathVariable Long ownerId) throws Exception {
        return salonService.getSalonByOwnerId(ownerId);
    }

    @GetMapping("/api/searchSalonByCity")
    public List<Salon> searchSalonByCity(@RequestParam String city) {
        return salonService.searchSalonByCity(city);
    }

    @GetMapping("/api/getAllSalons")
    public List<Salon> getAllSalons() {
        return salonService.getAllSalons();
    }



}
