package com.example.travellog.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.travellog.model.Travel;
import com.example.travellog.repository.TravelRepository;

@RestController
@RequestMapping("api/travels")
public class TravelController {

	@Autowired
	private TravelRepository repository;

	// Create new travel entries
	@PostMapping
	public Travel addTravel(@RequestBody Travel travel) {
	    return repository.save(travel);
	}

	// Get all the travel entries
	@GetMapping
	public List<Travel> getAllTravels() {
		return repository.findAll();
	}

	// Get all single travel by ID
	@GetMapping("/{id}")
	public Travel getTravelById(@PathVariable Long id) {
		return repository.findById(id).orElse(null);
	}

	// Update a Travel entry
	@PutMapping("/{id}")
	public Travel updateTravel(@PathVariable Long id, @RequestBody Travel updatedTravel) {
		Travel existingTravel = repository.findById(id).orElse(null);
		if (existingTravel != null) {
			existingTravel.setDestination(updatedTravel.getDestination());
			existingTravel.setDescription(updatedTravel.getDescription());
			existingTravel.setDate(updatedTravel.getDate());
			return repository.save(existingTravel);
		}
		return null;
	}

	// Delete a Travel entry
	@DeleteMapping("/{id}")
	public String deleteTravel(@PathVariable Long id) {
		repository.deleteById(id);
		return "Travel with ID" + id + "deleted succesfully.";
	}
}
