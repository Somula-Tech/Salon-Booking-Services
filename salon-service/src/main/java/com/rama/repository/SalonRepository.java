package com.rama.repository;

import com.rama.model.Salon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SalonRepository extends JpaRepository<Salon, Long> {

        Optional<Salon> findByOwnerId(Long id);

        @Query(
                "select s from Salon s where" +
                    "(lower(s.name) like lower(CONCAT('%', :keyword, '%')) OR"  +
                    "lower(s.city) like lower(CONCAT('%', :keyword, '%')) OR" +
                    "lower(s.address) like lower(CONCAT('%', :keyword, '%')) )"
        )
        List<Salon> searchSalons(@Param("keyword") String keyword);


}
