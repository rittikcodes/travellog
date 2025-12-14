package com.example.travellog.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.travellog.repository.TravelRepository;
import com.example.travellog.model.Travel;
@Service
public class TravelService {
	
	@Autowired
	private TravelRepository repository;
	
	public List<Travel> getAllTravel() {
		return repository.findAll();
	}
	
	public Optional<Travel> getTravelById(Long id) {
		return repository.findById(id);
	}
	
	public Travel createTravel(Travel travel) {
		return repository.save(travel);
	}
	
	public String deleteTravel(Long id) {
		repository.deleteById(id);
		return "Travel with ID " + id + " deleted successfully";
	}
	
	public Travel updateTravel(Long id, Travel travelDetails) {
		
	}
}
