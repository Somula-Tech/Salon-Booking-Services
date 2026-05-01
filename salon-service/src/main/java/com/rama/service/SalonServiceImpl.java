package com.rama.service;

import com.rama.model.Salon;
import com.rama.payload.dto.SalonDTO;
import com.rama.payload.dto.UserDTO;
import com.rama.repository.SalonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SalonServiceImpl implements SalonService {


    private final SalonRepository salonRepository;

    @Override
    public Salon createSalon(SalonDTO salon, UserDTO user) {


        Salon createSalon = new Salon();
        createSalon.setName(salon.getName());
        createSalon.setAddress(salon.getAddress());
        createSalon.setCity(salon.getCity());
        createSalon.setEmail(salon.getEmail());
        createSalon.setPhoneNumber(salon.getPhoneNumber());
        createSalon.setOwnerId(salon.getOwnerId());
        createSalon.setOpeningTime(salon.getOpeningTime());
        createSalon.setClosingTime(salon.getClosingTime());
        createSalon.setImages(salon.getImages());
        return salonRepository.save(createSalon);
    }

    @Override
    public Salon updateSalon(SalonDTO salon, UserDTO user, Long salonId) throws Exception {
        Salon existingSalon = salonRepository.findById(salonId).orElse(null);
        if (existingSalon != null && existingSalon.getOwnerId().equals(user.getId())) {
            existingSalon.setName(salon.getName());
            existingSalon.setAddress(salon.getAddress());
            existingSalon.setCity(salon.getCity());
            existingSalon.setEmail(salon.getEmail());
            existingSalon.setPhoneNumber(salon.getPhoneNumber());
            existingSalon.setOwnerId(salon.getOwnerId());
            existingSalon.setOpeningTime(salon.getOpeningTime());
            existingSalon.setClosingTime(salon.getClosingTime());
            existingSalon.setImages(salon.getImages());
        return salonRepository.save(existingSalon);
        }
        throw new Exception("Salon not found or user is not the owner of the salon");
    }

    @Override
    public List<Salon> getAllSalons() {
        return salonRepository.findAll();
    }

    @Override
    public Salon getSalonById(Long salonId) throws Exception {
        Optional<Salon> getSalons = salonRepository.findById(salonId);
        if(getSalons.isPresent()){
            return getSalons.get();
        }
        throw new Exception("salon not found by id "+salonId);
    }

    @Override
    public Salon getSalonByOwnerId(Long ownerId) throws Exception {
        Optional<Salon> getSalonByOwnerId = salonRepository.findByOwnerId(ownerId);
        if(getSalonByOwnerId.isPresent()) {
            return getSalonByOwnerId.get();
        }
        throw new Exception("salon not found by owner id "+ownerId);
    }

    @Override
    public List<Salon> searchSalonByCity(String city) {
        return salonRepository.searchSalons(city);
    }
}
