package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.interfaces.iPersonaService;

@RestController
@RequestMapping("/api/v1/entities/persona")//https://localhost:8080//api/v1/entities/persona  
public class PersonaController {
	
	@Autowired
	private iPersonaService service;
	
	@GetMapping("/")
	public ResponseEntity<?> readPersonas(){
		try {
			return ResponseEntity.ok(service.listarTodos());
			
		}catch (Exception e) {
			return ResponseEntity.status(404).body(e);
		}
	}

}
