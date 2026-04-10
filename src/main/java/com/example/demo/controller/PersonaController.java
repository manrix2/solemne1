package com.example.demo.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
	@GetMapping("/{id}")
	public ResponseEntity<?> readPersonaById(@PathVariable Long id){
		try {
			if (service.findbyid(id)== null) {
				return ResponseEntity.status(404).body("Persona no encontrada. ID: "+ id+ "\n");
			}else
				return ResponseEntity.ok(service.findbyid(id));
		}catch (Exception e) {
			e.printStackTrace();
			return null;
	}

	}
	@DeleteMapping("/{id}")
	public ResponseEntity<?> DeleteById(@PathVariable Long id){
		try {
			service.deletebyid(id);
			return ResponseEntity.ok().body("Persona eliminada con exito. ID: "+ id+ " \n");
		}catch (Exception e) {
			return ResponseEntity.status(500).body("Error al eliminar persona. ID: "+ id+ " \n");
	}

	}
	
}
