package com.example.travellog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.travellog.model.Travel;

public interface TravelRepository extends JpaRepository<Travel, Long> {

}
