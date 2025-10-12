package com.example.travellog.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	@GetMapping("/")
	public String home() {
		return "Welcome to Travel Log API! 🚀 Use /api/travels to interact.";
	}
}
